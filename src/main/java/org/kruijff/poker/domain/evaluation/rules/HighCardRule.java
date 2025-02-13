package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class HighCardRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        return true;
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks1 = getRanks(rankCounts, 1);
        return switch (ranks1.length) {
            case 1 -> new HandValue(Ranking.HIGH_CARD, ranks1[0]);
            case 2 -> new HandValue(Ranking.HIGH_CARD, ranks1[0], ranks1[1]);
            case 3 -> new HandValue(Ranking.HIGH_CARD, ranks1[0], ranks1[1], ranks1[2]);
            case 4 -> new HandValue(Ranking.HIGH_CARD, ranks1[0], ranks1[1], ranks1[2], ranks1[3]);
            default -> new HandValue(Ranking.HIGH_CARD, ranks1[0], ranks1[1], ranks1[2], ranks1[3], ranks1[4]);
        };
    }
}
