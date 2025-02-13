package org.kruijff.poker.domain;

import java.util.*;
import java.util.function.*;

public class Card implements Comparable<Card> {
    public static final int MAX = Suite.MAX * Rank.MAX;

    private final Suite suite;
    private final Rank rank;

    public static Card[] create(String cards, String delimiter) {
        String[] input = cards.split(delimiter);
        if (input.length == 0 || input[0].isEmpty())
            return new Card[0];

        Card[] result = new Card[input.length];
        for (int i = 0; i < result.length; ++i)
            result[i] = create(input[i]);
        return result;
    }

    public static Card create(String card) {
        return create(
                Suite.get(card.charAt(0)),
                Rank.get(card.substring(1)));
    }

    public static Card create(Suite suite, Rank rank) {
        return new Card(suite, rank);
    }

    private Card(Suite suite, Rank rank) {
        this.suite = suite;
        this.rank = rank;
    }

    public Suite suite() {
        return suite;
    }

    public Rank rank() {
        return rank;
    }

    @Override
    public int compareTo(Card other) {
        int r = -this.rank.compareTo(other.rank);
        return r != 0 ? r : this.suite.compareTo(other.suite);
    }

    @SafeVarargs
    public final <K, T> boolean anyMatch(Function<Card, K> classifier, T... arr) {
        K k = classifier.apply(this);
        for (T t : arr)
            if (t.equals(k))
                return true;
        return false;
    }

    public final <K, T> boolean noneMatch(Function<Card, K> classifier, T... arr) {
        K k = classifier.apply(this);
        for (T t : arr)
            if (t.equals(k))
                return false;
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Card card)) return false;
        return suite == card.suite && rank == card.rank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(suite, rank);
    }

    @Override
    public String toString() {
        return suite.toString() + rank.toString();
    }

    public static String toString(Card... cards) {
        return Util.toString(cards, ":");
    }
}
