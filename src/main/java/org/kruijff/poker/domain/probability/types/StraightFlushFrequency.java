package org.kruijff.poker.domain.probability.types;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.probability.*;

import java.util.*;

import static org.kruijff.poker.domain.Util.*;

public class StraightFlushFrequency implements Frequency {
    public Pattern[] getPatterns() {
        Pattern[] arr = new Pattern[10];
        arr[0] = new DummyPattern(Rank.TEN, Rank.ACE);
        arr[1] = new PatternImpl(Rank.NINE, Rank.KING);
        arr[2] = new PatternImpl(Rank.EIGHT, Rank.QUEEN);
        arr[3] = new PatternImpl(Rank.SEVEN, Rank.JACK);
        arr[4] = new PatternImpl(Rank.SIX, Rank.TEN);
        arr[5] = new PatternImpl(Rank.FIVE, Rank.NINE);
        arr[6] = new PatternImpl(Rank.FOUR, Rank.EIGHT);
        arr[7] = new PatternImpl(Rank.THREE, Rank.SEVEN);
        arr[8] = new PatternImpl(Rank.TWO, Rank.SIX);
        arr[9] = new PatternImpl(Rank.ACE, Rank.FIVE);
        return arr;
    }

    private record DummyPattern(Rank from, Rank to) implements Pattern {
        @Override
        public Key key() {
            return Key.create(to);
        }

        @Override
        public int freq(Hand hand, Key key, int expected) {
            return 0;
        }
    }

    private record PatternImpl(Rank from, Rank to) implements Pattern {
        public Key key() {
            return Key.create(to);
        }

        public int freq(Hand hand, Key key, int expected) {
            Map<Suite, Integer> count = hand.countBy(Card::suite, c -> c.rank().isWithin(from, to));
            int total = 0;
            for (Suite s : Suite.all())
                if (!hand.anyMatches(Card.create(s, to.next())))
                    total += calculateFrequently(hand, count.getOrDefault(s, 0));
            return total;
        }

        private int calculateFrequently(Hand hand, int hits) {
            int flops = hand.size() - hits;
            int drawsLeft = Poker.MAX_HAND_SIZE - hand.size();
            return switch (hits + drawsLeft) {
                case 0, 1, 2, 3, 4 -> 0;
                case 5 -> 1;
                case 6, 7 -> {
                    int n = Card.MAX - 6 - flops;
                    int r = Poker.MAX_HAND_SIZE - 5 - flops;
                    yield ncr(n, r).intValue();
                }
                default -> throw new IllegalStateException();
            };
        }

        @Override
        public String toString() {
            return "StraightFlushFrequency{" + from + " - " + to + '}';
        }
    }
}
