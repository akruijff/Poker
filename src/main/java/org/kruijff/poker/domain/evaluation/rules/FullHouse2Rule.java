package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class FullHouse2Rule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks3 = getRanks(rankCounts, 3);
        return rankCounts.containsValue(3) && ranks3.length >= 2;
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks3 = getRanks(rankCounts, 3);
        return new HandValue(Ranking.FULL_HOUSE, ranks3[0], ranks3[1]);
    }
}
