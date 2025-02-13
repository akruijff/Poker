package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("High cards")
class HighCardEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♦K:♣Q:♠J:♥2",
            "♥9:♦8:♣7:♠6:♥4",
            "♥K:♦J:♣7:♠6:♥5",
            "♥7:♦5:♣4:♠3:♥2",
            "♥7:♦5:♣4:♠3",
            "♥7:♦5:♣4",
            "♥7:♦5",
            "♥7",
    })
    @DisplayName ("are recognized as a high card")
    public void isHighCard(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.HIGH_CARD, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♦K:♣Q:♠J:♥2, A, K, Q, J, 2",
            "♥9:♦8:♣7:♠6:♥4, 9, 8, 7, 6, 4",
            "♥K:♦J:♣7:♠6:♥5, K, J, 7, 6, 5",
            "♥7:♦5:♣4:♠3:♥2, 7, 5, 4, 3, 2",
            "♥7:♦5:♣4:♠3,    7, 5, 4, 3, 0",
            "♥7:♦5:♣4,       7, 5, 4, 0, 0",
            "♥7:♦5,          7, 5, 0, 0, 0",
            "♥7,             7, 0, 0, 0, 0",
    })
    @DisplayName ("have a value and four kickers")
    public void rankHighCard(String cards, String value, String kicker1, String kicker2, String kicker3, String kicker4) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = kicker1.equals("0") ? new Rank[]{Rank.get(value)}
                : kicker2.equals("0") ? new Rank[]{Rank.get(value), Rank.get(kicker1)}
                : kicker3.equals("0") ? new Rank[]{Rank.get(value), Rank.get(kicker1), Rank.get(kicker2)}
                : kicker4.equals("0") ? new Rank[]{Rank.get(value), Rank.get(kicker1), Rank.get(kicker2), Rank.get(kicker3)}
                : new Rank[]{Rank.get(value), Rank.get(kicker1), Rank.get(kicker2), Rank.get(kicker3), Rank.get(kicker4)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
