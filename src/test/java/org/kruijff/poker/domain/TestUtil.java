package org.kruijff.poker.domain;

import org.kruijff.poker.domain.evaluation.*;
import org.kruijff.poker.domain.probability.*;

import java.util.*;
import java.util.function.*;

import static java.util.Collections.*;

public class TestUtil {
    public static Set<Hand> getAllCombinations(Function<Hand, Boolean> func, Hand hand, Card[] cards) {
        Set<Hand> result = new HashSet<>();
        Deque<Hand> stack = new ArrayDeque<>(singletonList(hand));
        Set<Hand> seen = new HashSet<>(singletonList(hand));
        while (!stack.isEmpty()) {
            Hand current = stack.pop();
            if (current.size() == Poker.MAX_HAND_SIZE)
                if (func.apply(current))
                   result.add(current);
            if (current.size() < Poker.MAX_HAND_SIZE)
                for (Card c : cards)
                    if (!current.anyMatches(c)) {
                        Hand newHand = current.add(c).sort();
                        if (!seen.contains(newHand)) {
                            stack.push(newHand);
                            seen.add(newHand);
                        }
                    }
        }
        return result;
    }

    public static Function<Hand, Boolean> matching(Ranking ranking, Frequency.Key key) {
        return hand -> {
            HandValue value = hand.evaluate();
            boolean a = value.ranking() == ranking;
            boolean b = Arrays.equals(value.ranks(), key.ranks());
            return a && b;
        };
    }

    public static List<Hand> getDifferences(Collection<Hand> set, Hand hand) {
        List<Hand> list = new ArrayList<>(set.size());
        for (Hand h : set)
            list.add(h.diff(hand));
        list.sort(Comparator.naturalOrder());
        return list;
    }

    public static void printHands(Set<Hand> set, Hand hand) {
        int i = 0;
        System.out.println("Looking for: " + hand);
        for (Hand h : set)
            System.out.println(++i + " Hand: " + h + " Diff: " + h.diff(hand));
    }
}
