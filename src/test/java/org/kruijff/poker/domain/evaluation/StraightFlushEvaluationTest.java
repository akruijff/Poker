package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

 class StraightFlushEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥K:♥Q:♥J:♥10:♥9:♥8",
            "♥K:♥Q:♥J:♥10:♥9",
            "♦J:♦10:♦9:♦7:♦8",
            "♣9:♣8:♣7:♣6:♣5",
            "♠6:♠2:♠4:♠3:♠5",
            "♥5:♥4:♥3:♥2:♥A",
            "♥A:♥5:♦5:♣5:♥4:♥3:♥2",
            "♥A:♥2:♥3:♥4:♦5:♣5:♥5"
    })
    @DisplayName ("are recognized as a straight flush")
    public void isStraightFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.STRAIGHT_FLUSH, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥K:♦Q:♥J:♥10:♥9:♥8",
            "♥K:♦Q:♥J:♥10:♥9",
            "♦J:♣10:♦9:♦7:♦8",
            "♣9:♥8:♣7:♣6:♣5",
            "♠6:♥2:♠4:♠3:♠5",
    })
    @DisplayName ("are recognized as not a royal flush")
    public void isNoStraightFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertNotSame(Ranking.STRAIGHT_FLUSH, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥K:♥Q:♥J:♥10:♥9, K",
            "♦J:♦10:♦9:♦7:♦8, J",
            "♣9:♣8:♣7:♣6:♣5, 9",
            "♠6:♠2:♠4:♠3:♠5, 6",
            "♥5:♥4:♥3:♥2:♥A, 5",
            "♥A:♥5:♦5:♣5:♥4:♥3:♥2, 5",
            "♥A:♥2:♥3:♥4:♦5:♣5:♥5, 5",
    })
    @DisplayName ("have a single value")
    public void rankStraightFlush(String cards, String value) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] e = Rank.get(value, ":");
        assertArrayEquals(e, h.evaluate().ranks());
    }
}
