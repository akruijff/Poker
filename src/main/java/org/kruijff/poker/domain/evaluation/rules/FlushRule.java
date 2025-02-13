package org.kruijff.poker.domain.evaluation.rules;

import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.evaluation.*;

import java.util.*;
import java.util.function.*;

import static java.lang.Math.*;
import static java.util.Arrays.*;

public class FlushRule implements HandRule {
    @Override
    public boolean matches(Hand hand, Map<Rank, Integer> rankCounts) {
        if (hand.size() < 5)
            return false;
        return hand.countBy(Card::suite).values().stream()
                .anyMatch(count -> count >= 5);
    }

    @Override
    public HandValue value(Hand hand, Map<Rank, Integer> rankCounts) {
        Suite s = hand.countBy(Card::suite).entrySet().stream()
                .filter(e -> e.getValue() >= 5)
                .map(Map.Entry::getKey)
                .findAny().orElseThrow();
        Rank[] arr = hand.stream()
                .filter(c -> c.suite() == s)
                .map(Card::rank)
                .toArray(Rank[]::new);
        sort(arr, Comparator.reverseOrder());
        return new HandValue(Ranking.FLUSH, copyOf(arr, min(5, arr.length)));
    }
}
