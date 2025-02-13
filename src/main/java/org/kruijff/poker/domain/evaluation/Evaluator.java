package org.kruijff.poker.domain.evaluation;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.rules.*;

import java.util.*;

public class Evaluator {
    private final HandRule[] rules;

    public Evaluator() {
        rules = new HandRule[11];
        rules[0] = new RoyalFlushRule();
        rules[1] = new StraightFlushRule();
        rules[2] = new FourOfAKindRule();
        rules[3] = new FullHouse1Rule();
        rules[4] = new FullHouse2Rule();
        rules[5] = new FlushRule();
        rules[6] = new StraightRule();
        rules[7] = new ThreeOfAKindRule();
        rules[8] = new TwoPairRule();
        rules[9] = new PairRule();
        rules[10] = new HighCardRule();
    }

    public HandValue evaluate(Hand hand) {
        Map<Rank, Integer> rankCounts = hand.countBy(Card::rank);
        for (HandRule rule : rules)
            if (rule.matches(hand, rankCounts))
                return rule.value(hand, rankCounts);
        throw new IllegalStateException("This should never  be thrown");
    }
}
