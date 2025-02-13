package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Four of a kinds")
class FourOfAKindEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♦A:♣A:♠A:♥9",
            "♣K:♠K:♦8:♥K:♦K",
            "♥Q:♣Q:♠Q:♥7:♦Q",
            "♠2:♦6:♣2:♥2:♦2",
            "♥4:♦4:♣4:♠4",
    })
    @DisplayName ("are recognized as a four of kind")
    public void isFourOfAKind(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.FOUR_OF_A_KIND, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♦A:♣A:♠A:♥9, A, 9",
            "♣K:♠K:♦8:♥K:♦K, K, 8",
            "♥Q:♣Q:♠Q:♥7:♦Q, Q, 7",
            "♠2:♦6:♣2:♥2:♦2, 2, 6",
            "♥4:♦4:♣4:♠4,    4, 2",
    })
    @DisplayName ("have a value and a kicker.")
    public void rankFourOfAKind(String cards, String value, String kicker) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = new Rank[]{Rank.get(value), Rank.get(kicker)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
