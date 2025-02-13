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

public class FourOfAKindFrequencyTest {
    private static final Ranking RANKING = Ranking.FOUR_OF_A_KIND;
    private Frequency strategy;

    @BeforeEach
    void setUp() {
        strategy = new FourOfAKindFrequency();
    }

    @Test
    public void totals() {
        Frequency.Result freq = strategy.freq(Hand.create(), Frequency.Key.create(), 224848);
        assertEquals(224848 , freq.total());
    }

    private static Stream<Arguments> provider() {
        return Stream.of(
                // Four of a kinds
                Arguments.of("♥A:♦A:♣A:♠A:♥K",       "A:K", 1081),
                Arguments.of("♥A:♦A:♣A:♠A:♥Q",       "A:Q",  903),
                Arguments.of("♥A:♦A:♣A:♠A:♥J",       "A:J",  741),
                Arguments.of("♥A:♦A:♣A:♠A:♥T",       "A:T",  595),
                Arguments.of("♥A:♦A:♣A:♠A:♥9",       "A:9",  465),
                Arguments.of("♥A:♦A:♣A:♠A:♥8",       "A:8",  351),
                Arguments.of("♥A:♦A:♣A:♠A:♥7",       "A:7",  253),
                Arguments.of("♥A:♦A:♣A:♠A:♥6",       "A:6",  171),
                Arguments.of("♥A:♦A:♣A:♠A:♥5",       "A:5",  105),
                Arguments.of("♥A:♦A:♣A:♠A:♥4",       "A:4",   55),
                Arguments.of("♥A:♦A:♣A:♠A:♥3",       "A:3",   21),
                Arguments.of("♥A:♦A:♣A:♠A:♥2",       "A:2",    3),

                Arguments.of("♥K:♦K:♣K:♠K:♥A",       "K:A", 1081),
                Arguments.of("♥Q:♦Q:♣Q:♠Q:♥A",       "Q:A", 1081),
                Arguments.of("♥J:♦J:♣J:♠J:♥A",       "J:A", 1081),
                Arguments.of("♥T:♦T:♣T:♠T:♥A",       "T:A", 1081),
                Arguments.of("♥9:♦9:♣9:♠9:♥A",       "9:A", 1081),
                Arguments.of("♥8:♦8:♣8:♠8:♥A",       "8:A", 1081),
                Arguments.of("♥7:♦7:♣7:♠7:♥A",       "7:A", 1081),
                Arguments.of("♥6:♦6:♣6:♠6:♥A",       "6:A", 1081),
                Arguments.of("♥5:♦5:♣5:♠5:♥A",       "5:A", 1081),
                Arguments.of("♥4:♦4:♣4:♠4:♥A",       "4:A", 1081),
                Arguments.of("♥3:♦3:♣3:♠3:♥A",       "3:A", 1081),
                Arguments.of("♥2:♦2:♣2:♠2:♥A",       "2:A", 1081),

                Arguments.of("♥A:♦A:♣A:♠A",           "A:K", 4052),
                Arguments.of("♥K:♦K:♣K:♠K",           "K:Q", 3364),
                Arguments.of("♥Q:♦Q:♣Q:♠Q",           "Q:J", 2740),
                Arguments.of("♥J:♦J:♣J:♠J",           "J:T", 2180),
                Arguments.of("♥T:♦T:♣T:♠T",           "T:9", 1684),
                Arguments.of("♥9:♦9:♣9:♠9",           "9:8", 1252),
                Arguments.of("♥8:♦8:♣8:♠8",           "8:7",  884),
                Arguments.of("♥7:♦7:♣7:♠7",           "7:6",  580),
                Arguments.of("♥6:♦6:♣6:♠6",           "6:5",  340),
                Arguments.of("♥5:♦5:♣5:♠5",           "5:4",  164),
                Arguments.of("♥4:♦4:♣4:♠4",           "4:3",   52),
                Arguments.of("♥3:♦3:♣3:♠3",           "3:2",    4),

                Arguments.of("♥2:♦2:♣2:♠2",           "2:A", 4052),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:K", 3364),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:Q", 2740),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:J", 2180),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:T", 1684),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:9", 1252),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:8",  884),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:7",  580),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:6",  340),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:5",  164),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:4",   52),
                Arguments.of("♥2:♦2:♣2:♠2",           "2:3",    4),

                // Additional or missing cards
                Arguments.of("♥A:♦A:♣A:♠A:♥K:♦9:♣8", "A:K",    1),
                Arguments.of("♥A:♦A:♣A:♠A:♥K:♦9",    "A:K",   46),
                Arguments.of("♥A:♦A:♣A:♠A",          "A:K", 4052),
                Arguments.of("♥A:♦A:♣A",             "A:K", 4052),

                // Full houses
                Arguments.of("♥A:♦A:♣A:♠K:♥K:♦9:♦8", "A:K",    0),
                Arguments.of("♥J:♦J:♣J:♠2:♥2:♦9",    "J:9",    1),
                Arguments.of("♥8:♦8:♣8:♠7:♥7",       "8:7",   22),
                Arguments.of("♥5:♦5:♣5:♠6:♥6",       "5:6",   14),
                Arguments.of("♥2:♦2:♣2:♠9:♥9",       "2:9",   26),

                // Three of kinds
                Arguments.of("♥A:♦A:♣A:♠K:♥Q:♦9:♦8", "A:K",    0),
                Arguments.of("♥J:♦J:♣J:♠2:♥3:♦9",    "J:9",    1),
                Arguments.of("♥8:♦8:♣8:♠9:♥7",       "8:9",   26),
                Arguments.of("♥5:♦5:♣5:♠6:♥4",       "5:6",   14),
                Arguments.of("♥2:♦2:♣2:♠9:♥3",       "2:9",   26),

                // Two pair
                Arguments.of("♥A:♦A:♣K:♠K:♥Q:♦9:♦8", "A:K",    0),
                Arguments.of("♥J:♦J:♣2:♠2:♥3:♦9",    "J:2",    0),
                Arguments.of("♥8:♦8:♣9:♠9:♥7",       "8:7",    0),
                Arguments.of("♥5:♦5:♣6:♠6:♥4",       "5:6",    1),
                Arguments.of("♥2:♦2:♣9:♠9:♥3",       "2:9",    1),

                // One pair
                Arguments.of("♥A:♦A:♣K:♠3:♥Q:♦9:♦8", "A:K",    0),
                Arguments.of("♥J:♦J:♣2:♠K:♥3:♦9",    "J:2",    0),
                Arguments.of("♥8:♦8:♣7:♠A:♥9",       "8:7",    0),
                Arguments.of("♥5:♦5:♣6:♠7:♥4",       "5:7",    1),
                Arguments.of("♥2:♦2:♣9:♠4:♥3",       "2:9",    1),

                // Random
                Arguments.of("♠3:♥7:♦9:♠2:♣J:♥5:♠A", "A:J",    0),
                Arguments.of("♦5:♣2:♥8:♣K:♦Q:♦3:♣A", "A:K",    0),
                Arguments.of("♥4:♣9:♦3:♣Q:♠T:♥A:♦8", "A:Q",    0));
    }

    @ParameterizedTest
    @MethodSource ("provider")
    public void calculate(String cards, String ranks, int expected) {
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Frequency.Key key = Frequency.Key.create(Rank.get(ranks, ":"));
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
        Frequency.Key key = Frequency.Key.create(Rank.get(rank, ":"));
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
        Comparator<Map.Entry<Rank, Integer>> byCount = Comparator.comparingInt(Map.Entry::getValue);
        Comparator<Map.Entry<Rank, Integer>> byRank = Comparator.comparing(Map.Entry::getKey, Comparator.reverseOrder());
        Rank[] arr = hand.countBy(Card::rank).entrySet().stream()
                .sorted(byCount.thenComparing(byRank))
                .map(Map.Entry::getKey)
                .limit(2)
                .toArray(Rank[]::new);
        return Frequency.Key.create(arr);
    }
}
