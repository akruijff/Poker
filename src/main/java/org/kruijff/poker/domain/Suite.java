package org.kruijff.poker.domain;

import java.util.*;
import java.util.stream.*;

public enum Suite {
    HEARTS,
    DIAMONDS,
    CLUBS,
    SPADES;

    public static final int MAX = 4;

    static public Suite[] all() {
        return new Suite[]{HEARTS, DIAMONDS, CLUBS, SPADES};
    }

    public static Suite get(char c) {
        return switch (c) {
            case '♥' -> HEARTS;
            case '♦' -> DIAMONDS;
            case '♣' -> CLUBS;
            case '♠' -> SPADES;
            default -> throw new IllegalStateException("Unexpected value: " + c);
        };
    }

    static public Stream<Suite> stream() {
        return Arrays.stream(all());
    }

    public String toString() {
        return switch (this) {
            case HEARTS -> "♥";
            case DIAMONDS -> "♦";
            case CLUBS -> "♣";
            case SPADES -> "♠";
        };
    }

    public static String toString(Suite... suites) {
        return Util.toString(suites, ":");
    }
}
