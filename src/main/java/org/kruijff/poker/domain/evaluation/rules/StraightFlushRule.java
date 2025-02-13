package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;

public class StraightFlushRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        if (hand.size() < 5)
            return false;

        int[] count = new int[36];
        Rank[] from = Rank.range(Rank.ACE, Rank.NINE);
        Rank[] to = Rank.range(Rank.FIVE, Rank.KING);
        for (Card c : hand)
            for (int i = 0; i < from.length; ++i)
                if (c.rank().isWithin(from[i], to[i]))
                    if (++count[c.suite().ordinal() + i * 4] >= 5)
                        return true;
        return false;
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Rank r = Rank.TWO;
        int[] count = new int[36];
        Rank[] from = Rank.range(Rank.ACE, Rank.NINE);
        Rank[] to = Rank.range(Rank.FIVE, Rank.KING);
        for (Card c : hand)
            for (int i = 0; i < from.length; ++i)
                if (c.rank().isWithin(from[i], to[i]))
                    if (++count[c.suite().ordinal() + i * 4] >= 5)
                        if (r.compareTo(to[i]) < 0)
                            r = to[i];
        return new HandValue(Ranking.STRAIGHT_FLUSH, r);
    }
}
