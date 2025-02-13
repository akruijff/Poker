package org.kruijff.poker.domain.evaluation;

import org.kruijff.poker.domain.*;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.*;
import java.util.function.*;

import static java.util.Arrays.*;

public class Util {
    public static Rank[] getRanks(Map<Rank, Integer> rankCounts, int count) {
        Rank[] result = filterByCount(rankCounts, count);
        Arrays.sort(result, Comparator.reverseOrder());
        return result;
    }

    private static Rank[] filterByCount(Map<Rank, Integer> rankCounts, int count) {
        Rank[] arr = new Rank[rankCounts.size()];
        int i = -1;
        for (Map.Entry<Rank, Integer> e : rankCounts.entrySet())
            if (e.getValue() == count)
                arr[++i] = e.getKey();
        return copyOf(arr, ++i);
    }

    public static List<Rank> uniqueRanks(Hand hand) {
        List<Rank> rankList = new ArrayList<>();
        for (Card card : hand) {
            Rank r = card.rank();
            if (!rankList.contains(r))
                rankList.add(r);
        }
        Collections.sort(rankList);
        return rankList;
    }
}