package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.Util;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class StraightRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        if (hand.size() < 5)
            return false;

        List<Rank> ranks = Util.uniqueRanks(hand);
        return isConsecutiveStraight(ranks) || isLowestStraight(ranks);
    }

    private static boolean isConsecutiveStraight(List<Rank> ranks) {
        int count = 1;
        for (int i = 1; i < ranks.size(); ++i)
            if (isBreakInStraight(ranks, i))
                count = 1;
            else if (++count == 5)
                return true;
        return false;
    }

    private static boolean isBreakInStraight(List<Rank> ranks, int index) {
        return ranks.get(index).ordinal() != ranks.get(index - 1).ordinal() + 1;
    }

    private static boolean isLowestStraight(List<Rank> ranks) {
        return ranks.contains(Rank.ACE) &&
                ranks.contains(Rank.TWO) &&
                ranks.contains(Rank.THREE) &&
                ranks.contains(Rank.FOUR) &&
                ranks.contains(Rank.FIVE);
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks1 = getRanks(rankCounts, 1);
        if (ranks1[0].equals(Rank.ACE))
            return new HandValue(Ranking.STRAIGHT, ranks1[1]);
        return new HandValue(Ranking.STRAIGHT, ranks1[0]);
    }
}
