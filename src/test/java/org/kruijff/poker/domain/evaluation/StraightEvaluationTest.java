package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Straights")
class StraightEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥K:♦Q:♠10:♥9:♣J",
            "♦J:♣10:♠9:♥8:♥Q",
            "♥2:♥6:♦5:♣4:♠3",
            "♥9:♠6:♦8:♣7:♥5",
            "♥5:♠4:♦3:♣2:♥A",
    })
    @DisplayName ("are recognized as a straight")
    public void isStraight(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.STRAIGHT, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥K:♦Q:♠10:♥9:♣J, K",
            "♦J:♣10:♠9:♥8:♥Q, Q",
            "♥2:♥6:♦5:♣4:♠3, 6",
            "♥9:♠6:♦8:♣7:♥5, 9",
            "♥5:♠4:♦3:♣2:♥A, 5",
    })
    @DisplayName ("have a single value")
    public void rankStraight(String cards, String value1) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = {Rank.get(value1)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
