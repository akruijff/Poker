package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("FlushFrequency")
class FlushEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♥J:♥8:♥5:♥2:♥4",
            "♥A:♦J:♥8:♥5:♥2:♥4",
            "♦K:♦J:♦8:♦5:♦2",
            "♣Q:♣J:♣8:♣5:♣2",
            "♠A:♠J:♠9:♠5:♠2",
    })
    @DisplayName ("are recognized as a flush")
    public void isFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.FLUSH, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♦J:♥8:♥5:♥2",
            "♦K:♥J:♦8:♦5:♦2",
            "♣Q:♥J:♣8:♣5:♣2",
            "♠A:♥J:♠9:♠5:♠2",
    })
    @DisplayName ("are recognized as a flush")
    public void isNoFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertNotSame(Ranking.FLUSH, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♥J:♥8:♥5:♥2, A:J:8:5:2",
            "♦K:♦J:♦8:♦5:♦2, K:J:8:5:2",
            "♣Q:♣J:♣8:♣5:♣2, Q:J:8:5:2",
            "♠A:♠J:♠9:♠5:♠2, A:J:9:5:2",
    })
    @DisplayName ("have a five values")
    public void rankFlush(String cards, String expected) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] arr = Rank.get(expected, ":");
        assertArrayEquals(arr, h.evaluate().ranks());
    }
}
