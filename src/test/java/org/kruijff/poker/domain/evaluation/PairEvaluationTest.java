package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Pairs")
class PairEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♥Q:♦A:♣2:♠K",
            "♥4:♦2:♥8:♣3:♠3",
            "♥7:♦3:♣9:♥5:♠9",
            "♥4:♦3:♣6:♠6:♥J",
            "♥4:♦3:♣6:♠6",
            "♦3:♣6:♠6",
            "♣6:♠6",
    })
    @DisplayName ("are recognized as a pair")
    public void isAPair(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.PAIR, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♥Q:♦A:♣2:♠K, A, K, Q, 2",
            "♥4:♦2:♥8:♣3:♠3, 3, 8, 4, 2",
            "♥7:♦3:♣9:♥5:♠9, 9, 7, 5, 3",
            "♥4:♦3:♣6:♠6:♥J, 6, J, 4, 3",
            "♥4:♣6:♠6:♥J,    6, J, 4, 0",
            "♣6:♠6:♥J,       6, J, 0, 0",
            "♣6:♠6,          6, 0, 0, 0",
    })
    @DisplayName ("have a value and three kicker")
    public void rankAPair(String cards, String value, String kicker1, String kicker2, String kicker3) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = kicker1.equals("0") ? new Rank[]{Rank.get(value)}
                : kicker2.equals("0") ? new Rank[]{Rank.get(value), Rank.get(kicker1)}
                : kicker3.equals("0") ? new Rank[]{Rank.get(value), Rank.get(kicker1), Rank.get(kicker2)}
                : new Rank[]{Rank.get(value), Rank.get(kicker1), Rank.get(kicker2), Rank.get(kicker3)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
