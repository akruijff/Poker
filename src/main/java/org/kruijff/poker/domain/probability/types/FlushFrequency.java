package org.kruijff.poker.domain.probability.types;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.probability.*;

import static java.util.Arrays.stream;
import static java.util.stream.Stream.concat;
import static org.kruijff.poker.domain.Util.*;

public class FlushFrequency implements Frequency {
    private final Pattern[] straightFlushes;

    public FlushFrequency() {
        straightFlushes = new StraightFlushFrequency().getPatterns();
        straightFlushes[0] = new RoyalFlushFrequency().getPatterns()[0];
    }

    @Override
    public Pattern[] getPatterns() {
        int i = -1;
        int j = -1;
        Rank[] rank = Rank.values();
        Pattern[] pattern = new Pattern[1287];
        for (int a = 0; a < rank.length - 4; ++a)
            for (int b = a + 1; b < rank.length - 3; ++b)
                for (int c = b + 1; c < rank.length - 2; ++c)
                    for (int d = c + 1; d < rank.length - 1; ++d)
                        for (int e = d + 1; e < rank.length; ++e) {
                            boolean straight = rank[a].next() == rank[b]
                                    && rank[b].next() == rank[c]
                                    && rank[c].next() == rank[d]
                                    && rank[d].next() == rank[e];
                            pattern[++i] = straight
                                    ? new FixedValuePattern(0, rank[e], rank[d], rank[c], rank[b], rank[a])
                                    : new PatternImpl(rank[e], rank[d], rank[c], rank[b], rank[a]);
                        }
        return pattern;
    }

    private record PatternImpl(Rank... ranks) implements Pattern {
        @Override
        public Key key() {
            return Key.create(ranks);
        }

        @Override
        public int freq(Hand hand, Key key, int expected) {
            int total = 0;
            for (Suite s : Suite.all())
                total += calculateFrequently(hand, s, key, expected);
            return total;
        }

        private int calculateFrequently(Hand hand, Suite s, Key key, int expected) {
            boolean isStraight = isStraight(hand, s);
            if (isStraight)
                return 0;

            boolean isOtherFlush = isIsOtherFlush(hand, s);
            if (isOtherFlush)
                return 0;

            int drawsLeft = Poker.MAX_HAND_SIZE - hand.size();
            int hits1 = hand.count(c -> c.suite() == s);
            int hits2 = hand.count(c -> c.suite() == s && c.anyMatch(Card::rank, ranks));

            Hand h = Hand.create(hand.stream()
                    .filter(c -> c.suite() == s)
                    .sorted()
                    .limit(5)
                    .toArray(Card[]::new));

            if (hits1 + drawsLeft < 5)
                return 0;

            Key k = key();
            int flops1 = hand.size() - hits1;
            int flops2 = hand.count(c -> c.suite() != s || c.noneMatch(Card::rank, ranks));
            int additionalCards = countAdditionalCards(hand, s);
            int z = ncr(39 + additionalCards - flops1, 2 - flops2).intValue();
            return z;
        }

        private boolean isStraight(Hand hand, Suite s) {
            int[] arr = concat(stream(ranks), hand.stream().filter(c -> c.suite() == s).map(Card::rank))
                    .distinct()
                    .sorted()
                    .mapToInt(Enum::ordinal)
                    .toArray();
            return isStraight(arr);
        }

        private static boolean isStraight(int[] array) {
            for (int i = 0; i <= array.length - 5; i++)
                if (array[i] + 1 == array[i + 1] &&
                        array[i] + 2 == array[i + 2] &&
                        array[i] + 3 == array[i + 3] &&
                        array[i] + 4 == array[i + 4])
                    return true;
            return false;
        }

        private boolean isIsOtherFlush(Hand hand, Suite s) {
            Hand h = Hand.create(hand.stream()
                    .filter(c -> c.suite() == s)
                    .sorted()
                    .limit(5)
                    .toArray(Card[]::new));
            return h.size() >= 5 && !h.allMatches(c -> c.anyMatch(Card::rank, ranks));
        }

        private int countAdditionalCards(Hand hand, Suite s) {
            Rank[] allRanks = Rank.values();
            Card[] allCards = new Card[allRanks.length];
            for (int i = 0, n = allCards.length; i < n; ++i)
                allCards[i] = Card.create(s, allRanks[i]);

            int x = 0;
            for (int i = 0, n = ranks[0].ordinal() - 3; i < n; ++i) {
                if (hand.anyMatches(allCards[i]) || patternMatches(allRanks[i]))
                    continue;
                int y = 0;
                if (hand.anyMatches(allCards[i + 1]) || patternMatches(allRanks[i + 1])) ++y;
                if (hand.anyMatches(allCards[i + 2]) || patternMatches(allRanks[i + 2])) ++y;
                if (hand.anyMatches(allCards[i + 3]) || patternMatches(allRanks[i + 3])) ++y;
                if (hand.anyMatches(allCards[i + 4]) || patternMatches(allRanks[i + 4])) ++y;
                if (y < 4)
                    ++x;
            }
            return x;
        }

        private boolean patternMatches(Rank rank) {
            for (Rank r : ranks)
                if (r.equals(rank))
                    return true;
            return false;
        }

        @Override
        public String toString() {
            return "FlushFrequency{" + Rank.toString(ranks) + '}';
        }
    }
}
