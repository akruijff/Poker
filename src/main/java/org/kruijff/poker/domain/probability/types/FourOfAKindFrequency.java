package org.kruijff.poker.domain.probability.types;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.probability.*;

import java.util.*;
import java.util.function.*;

import static java.lang.Math.*;
import static org.kruijff.poker.domain.Util.*;

public class FourOfAKindFrequency implements Frequency {
    @Override
    public Pattern[] getPatterns() {
        Pattern[] arr = new Pattern[13 * 12];
        int i = -1;
        for (Rank p : Rank.values())
            for (Rank s : Rank.values())
                if (p != s)
                    arr[++i] = new PatternImpl(p, s);
        return arr;
    }

    private record PatternImpl(Rank primary, Rank secondary) implements Pattern {
        @Override
        public Key key() {
            return Key.create(primary, secondary);
        }

        @Override
        public int freq(Hand hand, Key key, int expected) {
            Map<Rank, Integer> rankCount = hand.countBy(Card::rank, c -> c.rank() == primary || c.rank() == secondary);
            int primaryHits = rankCount.getOrDefault(primary, 0);
            int secondaryHits = rankCount.getOrDefault(secondary, 0);
            int flops = hand.size() - primaryHits - secondaryHits;
            int drawsLeft = Poker.MAX_HAND_SIZE - hand.size();

            return switch (primaryHits + min(1, secondaryHits) + drawsLeft) {
                case 0, 1, 2, 3, 4 -> 0;
                case 5 -> {
                    boolean found = hand.stream()
                            .map(Card::rank)
                            .anyMatch(r -> !r.equals(primary) && r.compareTo(secondary) < 0);
                    yield found ? 1 : 0;
                }
                default -> calc(primaryHits, secondaryHits, flops, drawsLeft);
            };
        }

        private int calc(int primaryHits, int secondaryHits, int flops, int drawsLeft) {
            int adjustment = primary.compareTo(secondary) < 0 ? 1 : 0;
            int rankCount = secondary.ordinal() - adjustment;
            int n1 = Suite.MAX * (rankCount + 1) - secondaryHits - flops;
            int r = drawsLeft + primaryHits - 4;
            int combinations1 = ncr(n1, r).intValue();
            if (secondaryHits != 0)
                return combinations1;

            int n2 = Suite.MAX * rankCount - secondaryHits - flops;
            int combinations2 = ncr(n2, r).intValue();
            return combinations1 - combinations2;
        }

        @Override
        public String toString() {
            return "FourOfAKindFrequency{" + primary + ", " + secondary + '}';
        }
    }
}
