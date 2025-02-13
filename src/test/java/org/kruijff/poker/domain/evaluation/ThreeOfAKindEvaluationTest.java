package org.kruijff.poker.domain.evaluation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName ("Three of a kinds")
class ThreeOfAKindEvaluationTest {
    @ParameterizedTest
    @CsvSource ({
            "♥A:♦A:♠A:♥2:♣3",
            "♥K:♦K:♠K:♥6:♣5",
            "♥Q:♦Q:♠Q:♥4:♣3",
            "♥J:♦J:♠J:♥9:♣7",
            "♥6:♦6:♠6:♥3",
            "♥4:♦4:♠4",
    })
    @DisplayName ("are recognized as a three of a kind")
    public void isThreeOfAKind(String cards) {
        Hand h = Hand.create(Card.create(cards, ":"));
        assertSame(Ranking.THREE_OF_A_KIND, h.evaluate().ranking());
    }

    @ParameterizedTest
    @CsvSource ({
            "♥A:♦A:♠A:♥2:♣3, A, 3, 2",
            "♥K:♦K:♠K:♥6:♣5, K, 6, 5",
            "♥Q:♦Q:♠Q:♥4:♣3, Q, 4, 3",
            "♥J:♦J:♠J:♥9:♣7, J, 9, 7",
            "♥6:♦6:♠6:♥3,    6, 3, 0",
            "♥4:♦4:♠4,       4, 0, 0",
    })
    @DisplayName ("have a values and two kicker")
    public void rankThreeOfAKind(String cards, String value, String kicker1, String kicker2) {
        Hand h = Hand.create(Card.create(cards, ":"));
        Rank[] expected = kicker1.equals("0") ? new Rank[]{Rank.get(value)}
                : kicker2.equals("0") ? new Rank[]{Rank.get(value), Rank.get(kicker1)}
                : new Rank[]{Rank.get(value), Rank.get(kicker1), Rank.get(kicker2)};
        assertArrayEquals(expected, h.evaluate().ranks());
    }
}
