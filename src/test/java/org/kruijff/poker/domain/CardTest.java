package org.kruijff.poker.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.kruijff.poker.domain.Rank.*;
import static org.kruijff.poker.domain.Suite.*;

@TestInstance (TestInstance.Lifecycle.PER_CLASS)
public class CardTest {
    private static Card[] createCards(String cards) {
        return Card.create(cards == null ? "" : cards, ":");
    }

    @Nested
    @DisplayName("When creating a card with a string")
    class CreateByString {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♥, A",     "♦K, ♦, K",     "♣q, ♣, q",     "♠j, ♠, j",     "♥10, ♥, T",
                "♦t, ♦, 10",    "♣9, ♣, 9",     "♠8, ♠, 8",     "♥7, ♥, 7",     "♦6, ♦, 6",
                "♣5, ♣, 5",     "♠4, ♠, 4",     "♥3, ♥, 3",     "♦2, ♦, 2",
        })
        @DisplayName("a card returned, if valid input is provided")
        void happy(String card, char suite, String rank) {
            Card c = Card.create(card);
            Suite s = Suite.get(suite);
            Rank r = Rank.get(rank);
            assertNotNull(c);
            assertEquals(s, c.suite());
            assertEquals(r, c.rank());
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥",
                "A",
                "♥x",
                "xA",
                "x",
                "xx",
        })
        @DisplayName("an exception is thrown, if invalid input is provided")
        void rainy(String card) {
            assertThrows(IllegalStateException.class, () -> Card.create(card));
        }
    }

    Stream<Arguments> providerForCreateByEnum() {
        return Stream.of(
                Arguments.of(HEARTS, Rank.ACE),
                Arguments.of(Suite.DIAMONDS, Rank.KING),
                Arguments.of(Suite.CLUBS, Rank.QUEEN),
                Arguments.of(Suite.SPADES, Rank.JACK),
                Arguments.of(HEARTS, Rank.TEN),
                Arguments.of(Suite.DIAMONDS, Rank.NINE),
                Arguments.of(Suite.CLUBS, Rank.EIGHT),
                Arguments.of(Suite.SPADES, Rank.SEVEN),
                Arguments.of(HEARTS, Rank.SIX),
                Arguments.of(Suite.DIAMONDS, Rank.FIVE),
                Arguments.of(Suite.CLUBS, Rank.FOUR),
                Arguments.of(Suite.SPADES, Rank.THREE),
                Arguments.of(HEARTS, Rank.TWO));
    }

    @ParameterizedTest
    @MethodSource("providerForCreateByEnum")
    @DisplayName("a card returned, if valid input is provided")
    void createByEnum(Suite suite, Rank rank) {
        Card c = Card.create(suite, rank);
        assertNotNull(c);
        assertEquals(suite, c.suite());
        assertEquals(rank, c.rank());
    }

    @Nested
    @DisplayName("When creating an array of cards")
    class CreateArray {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A:♦K, 2",
                "♥A:♦K:♣Q:♠J:♥10, 5",
        })
        @DisplayName("an array is returned, if valid input is provided")
        void happy(String cards, int expected) {
            Card[] arr = createCards(cards);
            assertNotNull(arr);
            assertEquals(expected, arr.length);
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥:A",
                "♦,x",
                "♥x:xA:xx",
        })
        @DisplayName("an exception is thrown, if valid input is provided")
        void rainy(String cards) {
            assertThrows(IllegalStateException.class, () -> createCards(cards));
        }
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
    @DisplayName("Two cards queried of equality")
    class Equals {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♥A",
                "♦K, ♦K",
        })
        @DisplayName("return true, if they have the same value")
        void happy(String first, String second) {
            Card f = Card.create(first);
            Card s = Card.create(second);
            assertEquals(f, s);
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♦A",
                "♦K, ♦A",
        })
        @DisplayName("return false, they don't the same value")
        void rainy(String first, String second) {
            Card f = Card.create(first);
            Card s = Card.create(second);
            assertNotEquals(f, s);
        }
    }

    @Nested
    @DisplayName("Two cards queried of hash code")
    class HashCode {
        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♥A",
                "♦K, ♦K",
        })
        @DisplayName("return the same hash code, when they are equal")
        void happy(String first, String second) {
            int f = Card.create(first).hashCode();
            int s = Card.create(second).hashCode();
            assertEquals(f, s);
        }

        @ParameterizedTest
        @CsvSource(value = {
                "♥A, ♦A",
                "♦K, ♦A",
        })
        @DisplayName("return the same hash code, when they are not equal")
        void rainy(String first, String second) {
            int f = Card.create(first).hashCode();
            int s = Card.create(second).hashCode();
            assertNotEquals(f, s);
        }
    }

    Stream<Arguments> providerForToString() {
        return Stream.of(
                Arguments.of(Card.create(HEARTS,   TWO),   "♥2"),
                Arguments.of(Card.create(DIAMONDS, THREE), "♦3"),
                Arguments.of(Card.create(CLUBS,    FOUR),  "♣4"),
                Arguments.of(Card.create(SPADES,   FIVE),  "♠5"),
                Arguments.of(Card.create(HEARTS,   SIX),   "♥6"),
                Arguments.of(Card.create(DIAMONDS, SEVEN), "♦7"),
                Arguments.of(Card.create(CLUBS,    EIGHT), "♣8"),
                Arguments.of(Card.create(SPADES,   NINE),  "♠9"),
                Arguments.of(Card.create(HEARTS,   TEN),   "♥10"),
                Arguments.of(Card.create(DIAMONDS, JACK),  "♦J"),
                Arguments.of(Card.create(CLUBS,    QUEEN), "♣Q"),
                Arguments.of(Card.create(SPADES,   KING),  "♠K"),
                Arguments.of(Card.create(HEARTS,   ACE),   "♥A"));
    }

    @ParameterizedTest
    @MethodSource("providerForToString")
    @DisplayName("A cards toString function returns a understandable string")
    void toString(Card card, String expected) {
        assertEquals(expected, card.toString());
    }
}
