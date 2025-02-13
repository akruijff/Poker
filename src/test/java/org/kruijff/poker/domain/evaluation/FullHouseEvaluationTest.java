package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Full houses")
class FullHouseEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♦A:♣A:♠9:♥9",
            "♥A:♦K:♣K:♠K:♥A",
            "♥3:♦2:♣2:♠2:♦3:♠3",
            "♥8:♦8:♣8:♠2:♥2:♣2",
    })
    @DisplayName ("are recognized as a full house")
    public void isFullHouse(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.FULL_HOUSE, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♦A:♣A:♠9:♥9,    A, 9",
            "♥A:♦K:♣K:♠K:♥A,    K, A",
            "♥3:♦2:♣2:♠2:♦3:♠3, 3, 2",
            "♥8:♦8:♣8:♠2:♥2:♣2, 8, 2",
    })
    @DisplayName ("have two values")
    public void rankFullHouse(String cards, String value1, String value2) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = {Rank.get(value1), Rank.get(value2)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
