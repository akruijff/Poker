package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Royal flushes")
class RoyalFlushEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♥K:♥Q:♥J:♥10:♥9:♥8",
            "♦A:♦Q:♦K:♦J:♦10",
            "♣A:♣K:♣Q:♣10:♣J",
            "♠10:♠J:♠Q:♠K:♠A",
    })
    @DisplayName ("are recognized as a royal flush")
    public void isRoyalFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.ROYAL_FLUSH, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♦K:♥Q:♥J:♥10",
            "♦Q:♦K:♦J:♦10:♦9",
            "♥A:♥K:♥Q:♥J:♦10:♥5:♦5",
    })
    @DisplayName ("are recognized as not a royal flush")
    public void isNoRoyalFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertNotSame(Ranking.ROYAL_FLUSH, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♥K:♥Q:♥J:♥10",
            "♦A:♦Q:♦K:♦J:♦10",
            "♣A:♣K:♣Q:♣10:♣J",
            "♠10:♠J:♠Q:♠K:♠A",
    })
    @DisplayName ("have no value")
    public void rankRoyalFlush(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertArrayEquals(new Rank[0], h.evaluate().ranks());
    }
}
