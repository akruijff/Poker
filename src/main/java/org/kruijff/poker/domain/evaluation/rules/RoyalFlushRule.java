package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

public class RoyalFlushRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        if (hand.size() < 5)
            return false;

        int[] count = new int[4];
        for (Card c : hand)
            if (c.rank().isWithin(Rank.TEN, Rank.ACE))
                if (++count[c.suite().ordinal()] >= 5)
                    return true;
        return false;
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        return new HandValue(Ranking.ROYAL_FLUSH);
    }
}
