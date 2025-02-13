package org.kruijff.poker.domain.evaluation;

import org.kruijff.poker.domain.*;

import java.util.*;

public record HandValue(Ranking ranking, Rank... ranks) {
    @Override
    public String toString() {
        return "HandValue{" +
                "ranking=" + ranking +
                ", ranks=" + Arrays.toString(ranks) +
                '}';
    }
}
