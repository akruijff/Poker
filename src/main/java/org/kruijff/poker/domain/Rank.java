package org.kruijff.poker.domain;

import java.util.*;
import java.util.stream.*;

public enum Rank {
    TWO,
    THREE,
    FOUR,
    FIVE,
    SIX,
    SEVEN,
    EIGHT,
    NINE,
    TEN,
    JACK,
    QUEEN,
    KING,
    ACE;

    public static final int MAX = 13;
    private Rank other;

    public static Rank get(int index) {
        return values()[index];
    }

    public static Rank[] get(String ranks, String delimiter) {
        String[] split = ranks.split(delimiter);
        Rank[] result = new Rank[split.length];
        for (int i = 0; i < split.length; ++i)
            result[i] = get(split[i]);
        return result;
    }

    public static Rank get(String str) {
        return switch (str.toUpperCase()) {
            case "2" -> TWO;
            case "3" -> THREE;
            case "4" -> FOUR;
            case "5" -> FIVE;
            case "6" -> SIX;
            case "7" -> SEVEN;
            case "8" -> EIGHT;
            case "9" -> NINE;
            case "10", "T" -> TEN;
            case "J" -> JACK;
            case "Q" -> QUEEN;
            case "K" -> KING;
            case "A" -> ACE;
            default -> throw new IllegalStateException("Unexpected value: " + (str.isEmpty() ? "<empty>" : str));
        };
    }

    public Rank previous() {
        return switch (this) {
            case TWO -> ACE;
            case THREE -> TWO;
            case FOUR -> THREE;
            case FIVE -> FOUR;
            case SIX -> FIVE;
            case SEVEN -> SIX;
            case EIGHT -> SEVEN;
            case NINE -> EIGHT;
            case TEN -> NINE;
            case JACK -> TEN;
            case QUEEN -> JACK;
            case KING -> QUEEN;
            case ACE -> KING;
        };
    }

    public Rank next() {
        return switch (this) {
            case TWO -> THREE;
            case THREE -> FOUR;
            case FOUR -> FIVE;
            case FIVE -> SIX;
            case SIX -> SEVEN;
            case SEVEN -> EIGHT;
            case EIGHT -> NINE;
            case NINE -> TEN;
            case TEN -> JACK;
            case JACK -> QUEEN;
            case QUEEN -> KING;
            case KING -> ACE;
            case ACE -> TWO;
        };
    }

    public static Rank[] range(Rank fromInclusive, Rank toInclusive) {
        Rank[] values = Rank.values();
        Rank[] arr = new Rank[toInclusive.ordinal() + (fromInclusive == ACE ? 2 : 1 - fromInclusive.ordinal())];
        int from = fromInclusive == ACE ? 0 : fromInclusive.ordinal();
        int offset = fromInclusive == ACE ? 1 : 0;
        System.arraycopy(values, ACE.ordinal(), arr, 0, offset);
        System.arraycopy(values, from, arr, offset, arr.length - offset);
        return arr;
    }

    public boolean isWithin(Rank fromInclusive, Rank toInclusive) {
        if (fromInclusive.equals(Rank.ACE))
            return equals(Rank.ACE) || compareTo(toInclusive) <= 0;
        return compareTo(fromInclusive) >= 0 && compareTo(toInclusive) <= 0;
    }

    static public Stream<Rank> stream() {
        return Arrays.stream(values());
    }

    public String toString() {
        return switch (this) {
            case TWO -> "2";
            case THREE -> "3";
            case FOUR -> "4";
            case FIVE -> "5";
            case SIX -> "6";
            case SEVEN -> "7";
            case EIGHT -> "8";
            case NINE -> "9";
            case TEN -> "10";
            case JACK -> "J";
            case QUEEN -> "Q";
            case KING -> "K";
            case ACE -> "A";
        };
    }

    public static String toString(Rank... ranks) {
        return Util.toString(ranks, ":");
    }
}
