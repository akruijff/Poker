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

public class RoyalFlushFrequencyTest {
    private static final Ranking RANKING = Ranking.ROYAL_FLUSH;
    private Frequency strategy;

    @BeforeEach
    void setUp() {
        strategy = new RoyalFlushFrequency();
    }

    @Test
    public void totals() {
        Frequency.Result freq = strategy.freq(Hand.create(), Frequency.Key.create(), 4324);
        assertEquals(4324 , freq.total());
    }

    private static Stream<Arguments> provider() {
        return Stream.of(
                // Royal flushes
                Arguments.of("♥A:♥K:♥Q:♥J:♥10",       1081),
                Arguments.of("♦A:♦K:♦Q:♦J:♦10",       1081),
                Arguments.of("♣A:♣K:♣Q:♣J:♣10",       1081),
                Arguments.of("♠A:♠K:♠Q:♠J:♠10",       1081),

                // Additional or missing cards
                Arguments.of("♥A:♥K:♥Q:♥J:♥10:♦9:♥8",    1),
                Arguments.of("♥A:♥K:♥Q:♥J:♥10:♦9",      46),
                Arguments.of("♥A:♥K:♥Q:♥J",            1081),
                Arguments.of("♥A:♥K:♥Q",               1081),
                Arguments.of("♥A:♥K",                  1084),

                // Straight flushes
                Arguments.of("♥K:♥Q:♥J:♥T:♥9",           46),
                Arguments.of("♣Q:♣J:♣T:♣9:♣8",           1),
                Arguments.of("♦J:♦T:♦9:♦8:♦7",           0),
                Arguments.of("♠T:♠9:♠8:♠7:♠6",           0),
                Arguments.of("♥9:♥8:♥7:♥6:♥5",           0),
                Arguments.of("♣8:♣7:♣6:♣5:♣4",           0),
                Arguments.of("♦7:♦6:♦5:♦4:♦3",           0),
                Arguments.of("♠6:♠5:♠4:♠3:♠2",           0),

                // Flushes
                Arguments.of("♥A:♥K:♥Q:♥J:♥9",          46),
                Arguments.of("♦K:♦T:♦9:♦8:♦7",           0),
                Arguments.of("♣9:♣7:♣6:♣5:♣4",           0),
                Arguments.of("♠8:♠5:♠4:♠3:♠2",           0),

                // Random
                Arguments.of("♠3:♠7:♠9:♠2:♠J",           0),
                Arguments.of("♦5:♦2:♦8:♦K:♦Q",           0),
                Arguments.of("♣4:♣9:♣3:♣Q:♣T",           0)
                        );
    }

    @ParameterizedTest
    @MethodSource ("provider")
    public void calculate(String cards, int expected) {
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Frequency.Key key = Frequency.Key.create();
        Frequency.Result freq = strategy.freq(hand, key, expected);
        assertEquals(expected, freq.get(key));
    }

    @ParameterizedTest
    @MethodSource ("provider")
    @Disabled
    public void verify(String cards, int expected) {
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Card[] draws = deck.draws(deck.size()).cards();
        Frequency.Key key = Frequency.Key.create();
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

    private Frequency.Key key(Hand hand) {
        return Frequency.Key.create();
    }
}
