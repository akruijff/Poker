package org.kruijff.poker.domain.probability.types;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.probability.*;

import java.util.*;

import static org.kruijff.poker.domain.Util.*;

public class RoyalFlushFrequency implements Frequency {
    public Pattern[] getPatterns() {
        Pattern[] arr = new Pattern[1];
        arr[0] = new PatternImpl(Rank.TEN, Rank.ACE);
        return arr;
    }

    private record PatternImpl(Rank from, Rank to) implements Pattern {
        public Key key() {
            return Key.create();
        }

        public int freq(Hand hand, Key key, int expected) {
            Map<Suite, Integer> count = hand.countBy(Card::suite, c -> c.rank().isWithin(from, to));
            int total = 0;
            for (Suite s : Suite.all())
                total += calculateFrequently(hand, count.getOrDefault(s, 0));
            return total;
        }

        private static int calculateFrequently(Hand hand, int hits) {
            int drawsLeft = Poker.MAX_HAND_SIZE - hand.size();
            int flops = hand.size() - hits;
            return switch (hits + drawsLeft) {
                case 0, 1, 2, 3, 4 -> 0;
                case 5 -> 1;
                case 6, 7 -> {
                    int n = Card.MAX - 5 - flops;
                    int r = Poker.MAX_HAND_SIZE - 5 - flops;
                    yield ncr(n, r).intValue();
                }
                default -> throw new IllegalStateException();
            };
        }

        @Override
        public String toString() {
            return "RoyalFlushFrequency{" + from + " - " + to + '}';
        }
    }
}
