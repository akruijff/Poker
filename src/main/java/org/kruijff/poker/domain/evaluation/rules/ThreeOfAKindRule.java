package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class ThreeOfAKindRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        return rankCounts.containsValue(3);
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks1 = getRanks(rankCounts, 1);
        Rank[] ranks3 = getRanks(rankCounts, 3);
        return switch (ranks1.length) {
            case 0 -> new HandValue(Ranking.THREE_OF_A_KIND, ranks3[0]);
            case 1 -> new HandValue(Ranking.THREE_OF_A_KIND, ranks3[0], ranks1[0]);
            default -> new HandValue(Ranking.THREE_OF_A_KIND, ranks3[0], ranks1[0], ranks1[1]);
        };
    }
}
