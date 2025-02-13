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

public class FullHouseFrequencyTest {
    private final Ranking RANKING = Ranking.FULL_HOUSE;
    private Frequency strategy;

    @BeforeEach
    void setUp() {
        strategy = new FullHouseFrequency();
    }

    @Test
    public void totals() {
        Frequency.Result freq = strategy.freq(Hand.create(), Frequency.Key.create(), 3473184);
        assertEquals(3473184 , freq.total());
    }

    private static Stream<Arguments> provider() {
        return Stream.of(
                Arguments.of("♥A:♦K:♣2:♠3:♥7:♦8:♣9", "A:9",    0),

                // Full houses
                Arguments.of("♥A:♦A:♣A:♠K:♥K",       "A:K",  1034),
                Arguments.of("♥J:♦J:♣J:♠2:♥2",       "J:2",   968),
                Arguments.of("♥8:♦8:♣8:♠7:♥7",       "8:7",   998),
                Arguments.of("♥5:♦5:♣5:♠6:♥6",       "5:6",   898),
                Arguments.of("♥2:♦2:♣2:♠9:♥9",       "2:9",   916),
                Arguments.of("♥A:♦A:♣A:♥9:♦9:♥3:♦2", "A:9",    1),
                Arguments.of("♥A:♦A:♣A:♥9:♦9:♥3:♦3", "A:9",    1),
                Arguments.of("♥A:♦A:♣A:♥9:♦9:♣9:♦2", "A:9",    1),

                // Additional or missing cards
                Arguments.of("♥A:♦A:♣A:♠K:♥K:♦9:♦8", "A:K",     1),
                Arguments.of("♥J:♦J:♣J:♠2:♥2:♦9",    "J:9",     3),
                Arguments.of("♥A:♦A:♣A:♠K:♥K:♦9",    "A:K",    45),

                // Four of a kinds
                Arguments.of("♥K:♦K:♣K:♠K:♥A",       "K:A",     0),
                Arguments.of("♥T:♦T:♣T:♠T:♥8",       "T:8",     0),
                Arguments.of("♥8:♦8:♣8:♠8:♥6",       "8:6",     0),
                Arguments.of("♥5:♦5:♣5:♠5:♥A",       "5:A",     0),
                Arguments.of("♥2:♦2:♣2:♠2:♥3",       "2:3",     0),

                // Three of kinds
                Arguments.of("♥A:♦A:♣A:♠K:♥Q:♦9:♦8", "A:K",     0),
                Arguments.of("♥J:♦J:♣J:♠2:♥3:♦9",    "J:9",     3),
                Arguments.of("♥8:♦8:♣8:♠9:♥7",       "8:9",   129),
                Arguments.of("♥5:♦5:♣5:♠6:♥4",       "5:6",   129),
                Arguments.of("♥2:♦2:♣2:♠9:♥3",       "2:9",   129),
                Arguments.of("♥T:♣T:♠T",              "T:4",  5528),

                // Two pair
                Arguments.of("♥A:♦A:♣K:♠K:♥Q:♦9:♦8", "A:K",     0),
                Arguments.of("♠9:♠3:♦6:♥9:♠2:♣2",    "9:2",     2),
                Arguments.of("♥J:♦J:♣2:♠2:♥3:♦9",    "J:2",     2),
                Arguments.of("♥8:♦8:♣9:♠9:♥7",       "8:7",     0),
                Arguments.of("♥5:♦5:♣6:♠6:♥4",       "5:6",    86),
                Arguments.of("♥2:♦2:♣9:♠9:♥3",       "2:9",    86),

                // One pair
                Arguments.of("♥A:♦A:♣K:♠3:♥Q:♦9:♦8", "A:K",     0),
                Arguments.of("♥J:♦J:♣2:♠K:♥3:♦9",    "J:2",     0),
                Arguments.of("♥8:♦8:♣7:♠A:♥9",       "8:7",     6),
                Arguments.of("♥5:♦5:♣6:♠7:♥4",       "5:7",     6),
                Arguments.of("♥2:♦2:♣9:♠4:♥3",       "2:9",     6),

                // Random
                Arguments.of("♠3:♥7:♦9:♠2:♣J:♥5:♠A", "A:J",     0),
                Arguments.of("♦5:♣2:♥8:♣K:♦Q:♦3:♣A", "A:K",     0),
                Arguments.of("♥4:♣9:♦3:♣Q:♠T:♥A:♦8", "A:Q",     0)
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
    @Disabled
    public void verify(String cards, String ranks, int expected) {
        Frequency.Key key = Frequency.Key.create(Rank.get(ranks, ":"));
        Deck deck = new Deck();
        Hand hand = deck.draw(Card.create(cards, ":"));
        Card[] draws = deck.draws(deck.size()).cards();
        Set<Hand> set = getAllCombinations(matching(RANKING, key), hand, draws);
        List<Hand> list = new ArrayList<>();
        for (Hand h : set)
            list.add(h.diff(hand));
        list.sort(Comparator.naturalOrder());
        int actual = set.size();
        assertEquals(expected, actual, hand.sort() + ", " + key);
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
        Map<Rank, Integer> rankCount = hand.countBy(Card::rank);
        Comparator<Map.Entry<Rank, Integer>> byCount = Comparator.comparingInt(Map.Entry::getValue);
        Comparator<Map.Entry<Rank, Integer>> byRank = Comparator.comparing(Map.Entry::getKey, Comparator.reverseOrder());
        Rank[] arr = rankCount.entrySet().stream()
                .sorted(byCount.thenComparing(byRank))
                .map(Map.Entry::getKey)
                .limit(2)
                .toArray(Rank[]::new);
        return Frequency.Key.create(arr);
    }
}
