package org.kruijff.poker.domain.evaluation;

import org.kruijff.poker.domain.*;

import java.util.*;

public interface HandRule {
    boolean matches(Hand hand, Map<Rank, Integer> rankCounts);
    HandValue value(Hand hand, Map<Rank, Integer> rankCounts);
}
