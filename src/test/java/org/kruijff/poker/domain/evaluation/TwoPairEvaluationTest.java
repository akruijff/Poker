package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Two pairs")
class TwoPairEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♥Q:♦A:♣K:♠K",
            "♥2:♦2:♥8:♣3:♠3",
            "♥7:♦7:♣9:♥5:♠9",
            "♥4:♦4:♣6:♠6:♥J",
            "♥3:♦3:♣5:♠5",
    })
    @DisplayName ("are recognized as two pair")
    public void isTwoPair(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.TWO_PAIR, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♥Q:♦A:♣K:♠K, A, K, Q",
            "♥2:♦2:♥8:♣3:♠3, 3, 2, 8",
            "♥7:♦7:♣9:♥5:♠9, 9, 7, 5",
            "♥4:♦4:♣6:♠6:♥J, 6, 4, J",
            "♥3:♦3:♣5:♠5,    5, 3, 0",
    })
    @DisplayName ("have two values and a kicker")
    public void rankTwoPair(String cards, String value1, String value2, String kicker) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = kicker.equals("0") ? new Rank[]{Rank.get(value1), Rank.get(value2)}
                : new Rank[]{Rank.get(value1), Rank.get(value2), Rank.get(kicker)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
