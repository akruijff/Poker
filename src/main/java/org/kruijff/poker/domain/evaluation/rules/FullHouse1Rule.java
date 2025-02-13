package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class FullHouse1Rule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        return rankCounts.containsValue(3) && rankCounts.containsValue(2);
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks2 = getRanks(rankCounts, 2);
        Rank[] ranks3 = getRanks(rankCounts, 3);
        return new HandValue(Ranking.FULL_HOUSE, ranks3[0], ranks2[0]);
    }
}
