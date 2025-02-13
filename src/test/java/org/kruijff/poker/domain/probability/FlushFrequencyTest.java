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

public class FlushFrequencyTest {
    private static final Ranking RANKING = Ranking.FLUSH;
    private Frequency strategy;

    @BeforeEach
    void setUp() {
        strategy = new FlushFrequency();
    }

    @Test
    public void totals() {
        Frequency.Result freq = strategy.freq(Hand.create(), Frequency.Key.create(), 4047644);
        List<Map.Entry<Frequency.Key, Integer>> list1 = freq.entrySet().stream()
                .filter(e -> e.getValue() < 0)
                .toList();
        List<Map.Entry<Frequency.Key, Integer>> list2 = freq.entrySet().stream()
                .filter(e -> e.getValue() == 0)
                .toList();
        List<Map.Entry<Frequency.Key, Integer>> list3 = freq.entrySet().stream()
                .filter(e -> e.getValue() > 0 && e.getValue() < 46)
                .toList();
        List<Map.Entry<Frequency.Key, Integer>> list4 = freq.entrySet().stream()
                .filter(e -> e.getValue() >= 46)
                .toList();
        assertEquals(4047644 , freq.total());
    }

    private static Stream<Arguments> provider() {
        return Stream.of(
//                // Flushes
//                Arguments.of("♥7:♥5:♥4:♥3:♥2",          "7:5:4:3:2",  741),
//                Arguments.of("♥8:♥7:♥6:♥5:♥3",          "8:7:6:5:3",  780),
//                Arguments.of("♥9:♥8:♥7:♥6:♥4",          "9:8:7:6:4",  820),
//                Arguments.of("♥A:♥K:♥Q:♥J:♥9",          "A:K:Q:J:9", 1035),
//
//                // Additional or missing cards
//                Arguments.of("♥7:♥5:♥4:♥3:♥2:♦A:♦K",    "7:5:4:3:2",    1),
//                Arguments.of("♥7:♥5:♥4:♥3:♥2:♦A",       "7:5:4:3:2",   38),
//                Arguments.of("♥7:♥5:♥4:♥3",             "7:5:4:3:2",  741),
//                Arguments.of("♥7:♥5:♥4",                "7:5:4:3:2",  741),
//                Arguments.of("♥7:♥5",                   "7:5:4:3:2",  744),
//
//                Arguments.of("♥8:♥7:♥6:♥5:♥3:♦A:♦K",    "8:7:6:5:3",    1),
//                Arguments.of("♥8:♥7:♥6:♥5:♥3:♦A",       "8:7:6:5:3",   39),
//                Arguments.of("♥8:♥7:♥6:♥5:♥3:♥2",       "8:7:6:5:3",   39),
//                Arguments.of("♥8:♥7:♥6:♥5",             "8:7:6:5:3",  780),
//                Arguments.of("♥8:♥7:♥6",                "8:7:6:5:3",  780),
//                Arguments.of("♥8:♥7",                   "8:7:6:5:3",  783),
//
//                Arguments.of("♥9:♥8:♥7:♥6:♥4:♦A:♦K",    "9:8:7:6:4",    1),
//                Arguments.of("♥9:♥8:♥7:♥6:♥4:♦A",       "9:8:7:6:4",   40),
//                Arguments.of("♥9:♥8:♥7:♥6:♥4:♥2",       "9:8:7:6:4",   40),
//                Arguments.of("♥9:♥8:♥7:♥6",             "9:8:7:6:4",  820),
//                Arguments.of("♥9:♥8:♥7",                "9:8:7:6:4",  820),
//                Arguments.of("♥9:♥8",                   "9:8:7:6:4",  823),
//
//                Arguments.of("♥A:♥K:♥Q:♥J:♥9:♦A:♦K",    "A:K:Q:J:9",    1),
//                Arguments.of("♥A:♥K:♥Q:♥J:♥9:♦A",       "A:K:Q:J:9",   45),
//                Arguments.of("♥A:♥K:♥Q:♥J:♥9:♥7",       "A:K:Q:J:9",   45),
//                Arguments.of("♥A:♥K:♥Q:♥J",             "A:K:Q:J:9", 1035),
//                Arguments.of("♥A:♥K:♥Q",                "A:K:Q:J:9", 1035),
//                Arguments.of("♥A:♥K",                   "A:K:Q:J:9", 1038),
//
//                // Straight flushes
//                Arguments.of("♥A:♥K:♥Q:♥J:♥T:♦A",      "A:K:Q:J:T",    0),
//                Arguments.of("♥K:♥Q:♥J:♥T:♥9:♦A",      "K:Q:J:T:9",    0),
//                Arguments.of("♥J:♥T:♥9:♥8:♥7:♦A",      "J:T:9:8:7",    0),
//                Arguments.of("♥T:♥9:♥8:♥7:♥6:♦A",      "T:9:8:7:6",    0),
//                Arguments.of("♥9:♥8:♥7:♥6:♥5:♦A",      "9:8:7:6:5",    0),
//                Arguments.of("♥8:♥7:♥6:♥5:♥4:♦A",      "8:7:6:5:4",    0),
//                Arguments.of("♥7:♥6:♥5:♥4:♥3:♦A",      "7:6:5:4:3",    0),
//                Arguments.of("♥6:♥5:♥4:♥3:♥2:♦A",      "6:5:4:3:2",    0),
//
//                // Random
//                Arguments.of("♠3:♥7:♦9:♠2:♣J:♥5:♠A",   "A:J:9:7:5",    0),
//                Arguments.of("♦5:♣2:♥8:♣K:♦Q:♦3:♣A",   "A:K:Q:8:5",    0),
//                Arguments.of("♥4:♣9:♦3:♣Q:♠T:♥A:♦8",   "A:Q:T:9:8",    0),
//                Arguments.of("♣K:♣J:♦T",                "K:Q:T:9:2",    1),
//                Arguments.of("♣9:♥6:♣6:♣5:♣T:♣J",      "J:T:6:5:4",    0),
//
                Arguments.of("♣9:♥6:♣6:♥J:♥T:♥5:♥4",    "J:T:6:5:4",    1),
                Arguments.of("♣9:♥6:♣6:♣J:♣T:♣5:♣4",    "J:T:6:5:4",    0),
                Arguments.of("♣9:♥6:♣6:♥J:♥T:♥5",       "J:T:6:5:4",    1),
                Arguments.of("♣9:♥6:♣6:♣J:♣T:♣5",       "J:T:6:5:4",    0),
                Arguments.of("♣9:♥6:♣6:♥J:♥T",          "J:T:6:5:4",    1),
                Arguments.of("♣9:♥6:♣6:♣J:♣T",          "J:T:6:5:4",    0),
                Arguments.of("♣9:♥6:♣6:♥J",             "J:T:6:5:4",    1),
                Arguments.of("♣9:♥6:♣6:♣J",             "J:T:6:5:4",    0),
                Arguments.of("♣9:♥6:♣6",                "J:T:6:5:4",    1),

                Arguments.of("♥7:♦6:♥5:♥Q:♥T:♥8:♥6",   "Q:T:8:7:6",    1),
                Arguments.of("♥7:♦6:♥5:♦Q:♦T:♦8:♦7",   "Q:T:8:7:6",    1),
                Arguments.of("♥7:♦6:♥5",                "Q:T:8:7:6",    2)
                        );
    }

    @ParameterizedTest
    @MethodSource ("provider")
    public void calculate(String cards, String ranks, int expected) {
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Frequency.Key key = Frequency.Key.create(Rank.get(ranks, ":"));
        Frequency.Result freq = strategy.freq(hand, key, expected);
        int actual = freq.get(key);
        assertEquals(expected, actual, hand.sort() + ", " + key);
    }

    @ParameterizedTest
    @MethodSource ("provider")
    public void verify(String cards, String ranks, int expected) {
        Frequency.Key key = Frequency.Key.create(Rank.get(ranks, ":"));
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Card[] draws = deck.draws(deck.size()).cards();
        Set<Hand> set = getAllCombinations(matching(RANKING, key), hand, draws);
        List<Hand> list = getDifferences(set, hand);
        printHands(set, hand);
        int actual = set.size();
        assertEquals(expected, actual, hand.sort() + ", " + key);
    }

    @RepeatedTest (10000)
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
        Random random = new Random();
        Rank[] arr = IntStream.generate(() -> random.nextInt(Rank.MAX))
                .distinct()
                .limit(5)
                .mapToObj(i -> Rank.values()[i])
                .sorted(Comparator.reverseOrder())
                .toArray(Rank[]::new);
        return Frequency.Key.create(arr);
    }
}
