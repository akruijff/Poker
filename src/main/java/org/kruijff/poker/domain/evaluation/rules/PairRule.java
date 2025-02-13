package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class PairRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        return rankCounts.containsValue(2);
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks1 = getRanks(rankCounts, 1);
        Rank[] ranks2 = getRanks(rankCounts, 2);
        return switch (ranks1.length) {
            case 0 -> new HandValue(Ranking.PAIR, ranks2[0]);
            case 1 -> new HandValue(Ranking.PAIR, ranks2[0], ranks1[0]);
            case 2 -> new HandValue(Ranking.PAIR, ranks2[0], ranks1[0], ranks1[1]);
            default -> new HandValue(Ranking.PAIR, ranks2[0], ranks1[0], ranks1[1], ranks1[2]);
        };
    }
}
