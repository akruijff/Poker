package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

import static org.kruijff.poker.domain.evaluation.Util.*;

public class TwoPairRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        return rankCounts.values().stream().filter(count -> count == 2).count() >= 2;
    }

    @SuppressWarnings ("SwitchStatementWithTooFewBranches")
    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank[] ranks1 = getRanks(rankCounts, 1);
        Rank[] ranks2 = getRanks(rankCounts, 2);
        return switch (ranks1.length) {
            case 0 -> new HandValue(Ranking.TWO_PAIR, ranks2[0], ranks2[1]);
            default -> new HandValue(Ranking.TWO_PAIR, ranks2[0], ranks2[1], ranks1[0]);
        };
    }
}
