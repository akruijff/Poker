package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

public class FourOfAKindRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        return rankCounts.containsValue(4);
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank primary = Rank.TWO;
        Rank secondary = Rank.TWO;
        for (Map.Entry<Rank, Integer> e : rankCounts.entrySet())
            if (e.getValue() == 4 && e.getKey().compareTo(primary) > 0)
                primary = e.getKey();
        for (Card c : hand)
            if (c.rank() != primary)
                if (c.rank().compareTo(secondary) > 0)
                    secondary = c.rank();
        return new HandValue(Ranking.FOUR_OF_A_KIND, primary, secondary);
    }
}
