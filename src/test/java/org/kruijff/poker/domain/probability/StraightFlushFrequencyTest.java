package org.kruijff.poker.domain.probability;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;
import org.kruijff.poker.domain.probability.types.*;

import java.util.*;
import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.kruijff.poker.domain.TestUtil.*;

public class StraightFlushFrequencyTest {
    private static final Ranking RANKING = Ranking.STRAIGHT_FLUSH;

    private Frequency strategy;

    @BeforeEach
    void setUp() {
        strategy = new StraightFlushFrequency();
    }

    @Test
    public void totals() {
        Frequency.Result freq = strategy.freq(Hand.create(), Frequency.Key.create(), 37260);
        assertEquals(37260 , freq.total());
    }

    private static Stream<Arguments> provider() {
        return Stream.of(
                // Straight flushes
                Arguments.of("♥K:♥Q:♥J:♥T:♥9",       "K",    1035),
                Arguments.of("♣Q:♣J:♣T:♣9:♣8",       "Q",    1035),
                Arguments.of("♦J:♦T:♦9:♦8:♦7",       "J",    1035),
                Arguments.of("♠T:♠9:♠8:♠7:♠6",       "T",    1035),
                Arguments.of("♥9:♥8:♥7:♥6:♥5",       "9",    1035),
                Arguments.of("♣8:♣7:♣6:♣5:♣4",       "8",    1035),
                Arguments.of("♦7:♦6:♦5:♦4:♦3",       "7",    1035),
                Arguments.of("♠6:♠5:♠4:♠3:♠2",       "6",    1035),

                // Additional or missing cards
                Arguments.of("♥K:♥Q:♥J:♥T:♥9:♦8:♣7", "K",       1),
                Arguments.of("♥K:♥Q:♥J:♥T:♥9:♦8",    "K",      45),
                Arguments.of("♥K:♥Q:♥J:♥T",          "K",    1035),
                Arguments.of("♥K:♥Q:♥J",             "K",    1035),
                Arguments.of("♥K:♥Q",                "K",    1038),

                // Royal flush
                Arguments.of("♥A:♥K:♥Q:♥J:♥10",      "A",      0),
                Arguments.of("♦A:♦K:♦Q:♦J:♦10",      "A",      0),
                Arguments.of("♣A:♣K:♣Q:♣J:♣10",      "A",      0),
                Arguments.of("♠A:♠K:♠Q:♠J:♠10",      "A",      0),

                // Flushes
                Arguments.of("♥K:♥Q:♥J:♥T:♥8",       "K",      45),
                Arguments.of("♦K:♦T:♦9:♦8:♦6",       "K",       1),
                Arguments.of("♣T:♣7:♣6:♣5:♣3",       "T",       1),
                Arguments.of("♠9:♠5:♠4:♠3:♠2",       "9",       0),

                // Random
                Arguments.of("♠3:♥7:♦9:♠2:♣J",       "J",       0),
                Arguments.of("♦5:♣2:♥8:♣K:♦Q",       "K",       0),
                Arguments.of("♥4:♣9:♦3:♣Q:♠T",       "Q",       0)
                );
    }

    @ParameterizedTest
    @MethodSource ("provider")
    public void calculate(String cards, String rank, int expected) {
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Frequency.Key key = Frequency.Key.create(Rank.get(rank));
        Frequency.Result freq = strategy.freq(hand, key, expected);
        assertEquals(expected, freq.get(key));
    }

    @ParameterizedTest
    @MethodSource ("provider")
    @Disabled
    public void verify(String cards, String rank, int expected) {
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Card[] draws = deck.draws(deck.size()).cards();
        Frequency.Key key = Frequency.Key.create(Rank.get(rank));
        assertEquals(expected, getAllCombinations(matching(RANKING, key), hand, draws).size());
    }

    @RepeatedTest (10000)
    @Disabled
    public void random() {
        Hand hand = null;
        Frequency.Key key = null;
        try {
            Deck deck = new Deck();
            deck.shuffle();
            hand = deck.draws(new Random().nextInt(3, 7));
            Card[] draws = deck.draws(deck.size()).cards();
            key = key(hand);
            int expected = getAllCombinations(matching(RANKING, key), hand, draws).size();
            Frequency.Result freq = strategy.freq(hand, key, 0);
            int actual = freq.get(key);
            assertEquals(expected, actual, hand.sort() + ", " + key);
        } catch(Exception ex) {
            fail("Exception thrown for hand: " + hand + " with key: " + key, ex);
        }
    }

    private static Frequency.Key key(Hand hand) {
        Rank[] arr = hand.stream()
                .map(Card::rank)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(1)
                .toArray(Rank[]::new);
        return Frequency.Key.create(arr);
    }
}
