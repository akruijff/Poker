package org.kruijff.poker.domain.probability.types;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.probability.*;

import java.util.*;

import static org.kruijff.poker.domain.Util.*;

public class FullHouseFrequency implements Frequency {
    public Pattern[] getPatterns() {
        Pattern[] arr = new Pattern[Rank.MAX * (Rank.MAX - 1)];
        int i = -1;
        for (Rank r1 : Rank.values())
            for (Rank r2 : Rank.values())
                if (r1 != r2)
                    arr[++i] = new PatternImpl(r1, r2);
        return arr;
    }

    private record PatternImpl(Rank primary, Rank secondary) implements Pattern {
        private static final int TRIPLE = 3;
        private static final int PAIR = 2;

        @Override
        public Key key() {
            return Key.create(primary, secondary);
        }

        @Override
        public int freq(Hand hand, Key key, int expected) {
            return new FrequencyCalculator(hand).calc(key, expected);
        }

        private class FrequencyCalculator {
            private final Hand hand;
            private final Hand[] filtered;
            private final int drawsLeft;

            public FrequencyCalculator(Hand hand) {
                this.hand = hand;
                filtered = hand.filter(
                        c -> c.rank() == primary,
                        c -> c.rank() == secondary,
                        c -> c.rank() != primary && c.rank() != secondary);
                drawsLeft = Poker.MAX_HAND_SIZE - hand.size();
            }

            public int calc(Key key, int expected) {
                if (5 - filtered[0].size() - filtered[1].size() > drawsLeft)
                    return 0;

                int firstTriple = getFirstTriple();
                int firstPair = getFirstPair();
                int twoKickers = getTwoKickers();
                int secondPair = getSecondPair();
                int secondTriple = getSecondTriple();
                int singleKicker = getSingleKicker();

                int t1 = firstTriple * firstPair * twoKickers;
                int t2 = firstTriple * firstPair * secondPair;
                int t3 = firstTriple * secondTriple * singleKicker;
                int t = t1 + t2 + t3;
                return t;
            }

            private int getFirstTriple() {
                int count = filtered[0].size();
                return switch (count) {
                    case 3 -> 1;
                    case 2, 1, 0 -> {
                        int firstTripleN = Suite.MAX - count;
                        int firstTripleR = TRIPLE - count;
                        yield ncr(firstTripleN, firstTripleR).intValue();
                    }
                    default -> 0;
                };
            }

            private int getFirstPair() {
                int count = filtered[1].size();
                return switch (count) {
                    case 2 -> 1;
                    case 1, 0 -> {
                        int firstPairN = Suite.MAX - count;
                        int firstPairR = PAIR - count;
                        yield ncr(firstPairN, firstPairR).intValue();
                    }
                    default -> 0;
                };
            }

            private int getTwoKickers() {
                int count = filtered[2].size();
                int twoKickersN = Suite.MAX * (Rank.MAX - 2 - count);
                int primaryR = TRIPLE - filtered[0].size();
                int secondaryR = PAIR - filtered[1].size();
                int twoKickersR = drawsLeft - primaryR - secondaryR;
                int twoKickersCombinations = ncr(twoKickersN, twoKickersR).intValue();
                int lowerKickerCombinations = ncr(Suite.MAX, Poker.PAIR).intValue() * (int) Rank.stream()
                        .filter(r -> r != primary && r.compareTo(secondary) > 0)
                        .count();
                return switch (count) {
                    case 2 -> {
                        Rank a = filtered[2].card(0).rank();
                        Rank b = filtered[2].card(1).rank();
                        yield a != b ? twoKickersCombinations : 0;
                    }
                    case 1 -> twoKickersCombinations;
                    case 0 -> twoKickersCombinations - lowerKickerCombinations;
                    default -> 0;
                };
            }

            private int getSecondPair() {
                Hand smaller = filtered[2].filter(c -> c.rank().compareTo(secondary) < 0);
                Map<Rank, Integer> count = smaller.countBy(Card::rank);

                List<Integer> list = new ArrayList<>(count.values());
                list.sort(Comparator.reverseOrder());
                for (int e : list)
                    return switch (e) {
                        case 2 -> 1;
                        case 1, 0 -> {
                            if (Poker.MAX_HAND_SIZE - TRIPLE - PAIR - filtered[2].size() < 1)
                                yield 0;
                            int firstPairN = Suite.MAX - e;
                            int firstPairR = PAIR - e;
                            yield ncr(firstPairN, firstPairR).intValue();
                        }
                        default -> 0;
                    };
                return 0;
            }

            private int getSecondTriple() {
                if (primary.compareTo(secondary) < 0)
                    return 0;
                int size = hand.filter(c -> c.rank() == secondary).size();
                if (size == 3)
                    return 1;
                if (drawsLeft < 3 - size)
                    return 0;
                int secondTripleN = Suite.MAX - size;
                int secondTripleR = TRIPLE - size;
                return ncr(secondTripleN, secondTripleR).intValue();
            }

            private int getSingleKicker() {
                int singleKickerN = Suite.MAX * (Rank.MAX - 2);
                int singleKickerR = 1;
                return switch (hand.filter(c -> c.rank() != primary && c.rank() != secondary).size()) {
                    case 1 -> 1;
                    case 0 -> ncr(singleKickerN, singleKickerR).intValue();
                    default -> 0;
                };
            }
        }

        @Override
        public String toString() {
            return "FullHouseFrequency{" + primary + ", " + secondary + '}';
        }
    }
}
