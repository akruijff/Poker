package org.kruijff.poker.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class HandTest {
    private static Hand createHand(String cards) {
        return Hand.create(createCards(cards));
    }

    private static Card[] createCards(String cards) {
        return cards == null ? new Card[0] : Card.create(cards, ":");
    }

    private static Card createCard(String card) {
        return Card.create(card);
    }

    @Test
    public void createEmptyHand() {
        Hand hand = Hand.create();
        assertTrue(hand.isEmpty());
        assertEquals(0, hand.size());
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♥K:♥Q:♥J:♥10",
            "♥Q:♥10:♥A:♥K:♥J",
            "♥A:♥A:♥A:♥A:♥A",
    })
    @DisplayName("A hand can be created with multiple cards")
    public void create(String initial) {
        Card[] arr = createCards(initial);
        Hand hand = Hand.create(arr);
        assertNotNull(hand);
        assertFalse(hand.isEmpty());
        assertEquals(arr.length, hand.size());
        assertTrue(hand.containsAll(arr));
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♥K,    ♥Q:♥J:♥10, ♥A:♥K:♥Q:♥J:♥10",
            "♦Q:♦A:♦K, ♦A:♦K,     ♦Q:♦A:♦K:♦A:♦K",
    })
    @DisplayName("Multiple cards can be added to a hand")
    void add(String initial, String adding, String expected) {
        Hand hand = createHand(initial)
                .add(createCards(adding));
        Card[] arr = createCards(expected);
        assertFalse(hand.isEmpty());
        assertEquals(arr.length, hand.size());
        assertTrue(hand.containsAll(arr));
    }

    @Nested
    @DisplayName("Accessing a card by it's index")
    class ByIndex {
        @ParameterizedTest
        @CsvSource (value = {
                "♥Q:♥A:♥K, 0, ♥Q",
                "♥Q:♥A:♥K, 1, ♥A",
                "♥Q:♥A:♥K, 2, ♥K",
        })
        @DisplayName("results in the card being returned, if it is available")
        void happy(String initial, int index, String expected) {
            Hand hand = createHand(initial);
            assertEquals(Card.create(expected), hand.card(index));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥Q:♥A:♥K,-1",
                "♥Q:♥A:♥K, 3",
        })
        @DisplayName("results an exception to be thrown, if it isn't available")
        void rainy(String initial, int index) {
            assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
                Hand hand = createHand(initial);
                hand.card(index);
            });
        }
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥Q:♥A:♥K, ♥Q:♥A:♥K",
            "♥A:♥K,    ♥A:♥K",
    })
    @DisplayName("A hand can return all the cards")
    void cards(String initial, String expected) {
        Hand hand = createHand(initial);
        Card[] cards = createCards(expected);
        assertArrayEquals(cards, hand.cards());
    }

    @Nested
    @DisplayName("Accessing a card by it's range with a single index (from)")
    class RangeFromIndex {
        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, 0, ♥A:♥K:♥Q:♥J:♥10",
                "♥A:♥K:♥Q:♥J:♥10, 1, ♥K:♥Q:♥J:♥10",
        })
        @DisplayName("returns the range, if the index is valid")
        void happy(String initial, int fromInclusive, String expected) {
            Hand hand = createHand(initial);
            Hand ranged = hand.range(fromInclusive);
            Card[] cards = createCards(expected);
            Card[] actual = ranged.cards();
            assertArrayEquals(cards, actual, "Hand: " + hand + ", expecting: " + Hand.create(cards));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, -1",
                "♥A:♥K:♥Q:♥J:♥10, 6",
        })
        @DisplayName("throws an exception, if the index is invalid")
        void rainy(String initial, int fromInclusive) {
            var ex = assertThrows(Exception.class, () -> createHand(initial).range(fromInclusive));
            assertTrue(ex instanceof ArrayIndexOutOfBoundsException || ex instanceof NegativeArraySizeException);
        }
    }

    @Nested
    @DisplayName("Accessing a card by it's range with a two indexes (from and to)")
    class RangeFromTo {
        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, 0, 5, ♥A:♥K:♥Q:♥J:♥10",
                "♥A:♥K:♥Q:♥J:♥10, 1, 4,  ♥K:♥Q:♥J",
        })
        @DisplayName("returns the range, if the indexes are valid")
        void happy(String initial, int fromInclusive, int toExclusive, String expected) {
            Hand hand = createHand(initial);
            Hand ranged = hand.range(fromInclusive, toExclusive);
            Card[] cards = createCards(expected);
            Card[] actual = ranged.cards();
            assertArrayEquals(cards, actual, "Hand: " + hand + ", expecting: " + Hand.create(cards));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, -1, 5",
                "♥A:♥K:♥Q:♥J:♥10, 0, 6",
        })
        @DisplayName("throws an exception, if the indexes are invalid")
        void rainy(String initial, int fromInclusive, int toExclusive) {
            assertThrows(ArrayIndexOutOfBoundsException.class, () -> createHand(initial).range(fromInclusive, toExclusive));
        }
    }

    @Nested
    @DisplayName("The query contains")
    class Contains {
        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, ♥A",
                "♥A:♥K:♥Q:♥J:♥10, ♥Q",
                "♥A:♥K:♥Q:♥J:♥10, ♥K",
        })
        @DisplayName("returns true, if the hand contains the card")
        void positive(String initial, String expected) {
            Hand hand = createHand(initial);
            Card card = createCard(expected);
            assertTrue(hand.containsAll(card));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, ♥2",
                "♥A:♥K:♥Q:♥J:♥10, ♥3",
                "♥A:♥K:♥Q:♥J:♥10, ♥5",
        })
        @DisplayName("returns false, if the hand doesn't contains the cards")
        void negative(String initial, String expected) {
            Hand hand = createHand(initial);
            Card card = createCard(expected);
            assertFalse(hand.containsAll(card));
        }
    }

    @Nested
    @DisplayName("The query containsAll")
    class ContainsAll {
        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, ♥A",
                "♥A:♥K:♥Q:♥J:♥10, ♥Q",
                "♥A:♥K:♥Q:♥J:♥10, ♥K:♥K",
        })
        @DisplayName("returns true, if the hand contains alle the cards")
        void positive(String initial, String expected) {
            Hand hand = createHand(initial);
            Card[] find = createCards(expected);
            assertTrue(hand.containsAll(find));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, ♥2",
                "♥A:♥K:♥Q:♥J:♥10, ♥3",
                "♥A:♥K:♥Q:♥J:♥10, ♥A:♥5",
        })
        @DisplayName("returns false, if the hand doesn't contain any of the cards")
        void negative(String initial, String expected) {
            Hand hand = createHand(initial);
            Card[] find = createCards(expected);
            assertFalse(hand.containsAll(find));
        }
    }

    @Nested
    @DisplayName("The query containsNone")
    class ContainsNone {
        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, ♥2",
                "♥A:♥K:♥Q:♥J:♥10, ♥3",
                "♥A:♥K:♥Q:♥J:♥10, ♥4:♥5",
        })
        @DisplayName("returns true, if the hand doesn't contains any of the cards")
        void positive(String initial, String expected) {
            Hand hand = createHand(initial);
            Card[] find = createCards(expected);
            assertTrue(hand.containsNone(find));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♥Q:♥J:♥10, ♥A",
                "♥A:♥K:♥Q:♥J:♥10, ♥K",
                "♥A:♥K:♥Q:♥J:♥10, ♥Q:♥5",
        })
        @DisplayName("returns false, if the hand contains any of the cards")
        void negative(String initial, String expected) {
            Hand hand = createHand(initial);
            Card[] find = createCards(expected);
            assertFalse(hand.containsNone(find));
        }
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♥K,    ♥A:♥K",
            "♦Q:♦A:♦K, ♦A:♦K:♦Q",
    })
    @DisplayName("A hand can be sorted")
    void sort(String initial, String expected) {
        Hand hand = createHand(initial);
        Hand sorted = hand.sort();
        assertEquals(createHand(expected), sorted);
    }

    @Nested
    @DisplayName("A hand can be filtered using a function")
    class Filter {
        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♦A:♦K, ♥, ♥A:♥K",
                "♦Q:♥A:♥K:♦K, ♥, ♥A:♥K",
        })
        @DisplayName("for example on suite")
        void bySuite(String initial, char suite, String expected) {
            Hand hand = createHand(initial);
            Suite s = Suite.get(suite);
            Hand filtered = hand.filter(c -> c.suite() == s);

            Card[] arr = createCards(expected);
            assertEquals(arr.length, filtered.size());
            assertTrue(hand.containsAll(arr));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "♥A:♥K:♦A:♦K, K, ♥K:♦K",
                "♦Q:♥A:♥K:♦K, K, ♥K:♦K",
        })
        @DisplayName("for example on rank")
        void filter(String initial, String rank, String expected) {
            Hand hand = createHand(initial);
            Rank r = Rank.get(rank);
            Hand filtered = hand.filter(c -> c.rank() == r);

            Card[] arr = createCards(expected);
            assertEquals(arr.length, filtered.size());
            assertTrue(hand.containsAll(arr));
        }
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♥K:♥Q:♥J:♥10, ♥A:♥K:♥Q:♥J:♥10, ",
            "♥A:♥K:♥Q:♥J:♥10, ♦A:♦K:♦Q:♦J:♦10, ♥A:♥K:♥Q:♥J:♥10",
    })
    @DisplayName("Two hand can be compared on differences")
    void diff(String initial, String comparing, String expected) {
        Hand hand = createHand(initial);
        Hand diff = hand.diff(createHand(comparing));
        assertEquals(createHand(expected), diff);
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♥K:♥Q:♥J:♥10, ♥A:♥K:♥Q:♥J:♥10, ♥A:♥K:♥Q:♥J:♥10",
            "♥A:♥K:♥Q:♥J:♥10, ♦A:♦K:♦Q:♦J:♦10, ",
            "♥10:♥J:♥Q:♥K:♥A, ♦A:♦K:♦Q:♦J:♦10, ",
    })
    @DisplayName("Two hand can be compared on similarities")
    void same(String initial, String comparing, String expected) {
        Hand hand = createHand(initial);
        Hand same = hand.same(createHand(comparing));
        assertEquals(createHand(expected), same);
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♦K:♣Q:♠J:♦10:♣9:♠8:♣7:♠6:♠5, ♥, 1",
            "♥A:♦K:♣Q:♠J:♦10:♣9:♠8:♣7:♠6:♠5, ♦, 2",
            "♥A:♦K:♣Q:♠J:♦10:♣9:♠8:♣7:♠6:♠5, ♣, 3",
            "♥A:♦K:♣Q:♠J:♦10:♣9:♠8:♣7:♠6:♠5, ♠, 4",
    })
    @DisplayName("A hand can searched for card that it doesn't have")
    void countBy(String initial, char count, int expected) {
        Hand hand = createHand(initial);
        Map<Suite, Integer> suiteCounts = hand.countBy(Card::suite);
        int actual = suiteCounts.get(Suite.get(count));
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource (value = {
            "♥A:♥K",
            "♦Q:♥A:♥K",
    })
    @DisplayName("Test hand iterator functionality")
    void iterator(String initial) {
        Card[] arr = createCards(initial);
        Hand hand = Hand.create(arr);

        Iterator<Card> iterator = hand.iterator();
        for (int i = 0; i < hand.size(); ++i) {
            assertTrue(iterator.hasNext());
            assertEquals(arr[i], iterator.next());
        }
        assertFalse(iterator.hasNext());
    }

    @Nested
    @DisplayName("Two cards compared to each-other")
    class CompareTo {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♥A, 0",
        })
        @DisplayName("return 0, if they are equal")
        void zero(String first, String second) {
            Card f = Card.create(first);
            Card s = Card.create(second);
            assertEquals(0, f.compareTo(s));
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♦A, ♥A",
                "♥K, ♥A",
        })
        @DisplayName("return a positive, if they are equal")
        void positive(String first, String second) {
            Card f = Card.create(first);
            Card s = Card.create(second);
            assertTrue(f.compareTo(s) > 0);
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♦A, -1",
                "♥A, ♥K, -1",
        })
        @DisplayName("return a negative, if they are equal")
        void negative(String first, String second) {
            Card f = Card.create(first);
            Card s = Card.create(second);
            assertTrue(f.compareTo(s) < 0);
        }
    }

    @Nested
    @DisplayName("Two hands queried of equality")
    class Equals {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A:♦K:♣Q:♠J, ♥A:♦K:♣Q:♠J",
                "♠2:♣3:♦4:♥5, ♠2:♣3:♦4:♥5",
        })
        @DisplayName("return true, if they have the same value")
        void happy(String first, String second) {
            Hand f = createHand(first);
            Hand s = createHand(second);
            assertEquals(f, s);
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥A:♦K:♣Q:♠J, ♠2:♣3:♦4:♥5",
                "♥A:♦K:♣Q:♠J, ♦A:♦K:♣Q:♠J",
                "♥A:♦K:♣Q:♠J, ♥A:♦A:♣Q:♠J",
        })
        @DisplayName("return false, they don't the same value")
        void rainy(String first, String second) {
            Hand f = createHand(first);
            Hand s = createHand(second);
            assertNotEquals(f, s);
        }
    }

    @Nested
    @DisplayName("Two hands queried of hash code")
    class HashCode {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A:♦K:♣Q:♠J, ♥A:♦K:♣Q:♠J",
                "♠2:♣3:♦4:♥5, ♠2:♣3:♦4:♥5",
        })
        @DisplayName("return the same hash code, when they are equal")
        void happy(String first, String second) {
            int f = createHand(first).hashCode();
            int s = createHand(second).hashCode();
            assertEquals(f, s);
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥A:♦K:♣Q:♠J, ♠2:♣3:♦4:♥5",
                "♥A:♦K:♣Q:♠J, ♦A:♦K:♣Q:♠J",
                "♥A:♦K:♣Q:♠J, ♥A:♦A:♣Q:♠J",
        })
        @DisplayName("return the same hash code, when they are not equal")
        void rainy(String first, String second) {
            int f = createHand(first).hashCode();
            int s = createHand(second).hashCode();
            assertNotEquals(f, s);
        }
    }
}
