package org.kruijff.poker.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.kruijff.poker.domain.Suite.*;

@TestInstance (TestInstance.Lifecycle.PER_CLASS)
public class SuiteTest {
    @TestInstance (TestInstance.Lifecycle.PER_CLASS)
    @Nested
    class GetByString {
        Stream<Arguments> providerForGetByString() {
            return Stream.of(
                    Arguments.of("♥", HEARTS),
                    Arguments.of("♦", DIAMONDS),
                    Arguments.of("♣", CLUBS),
                    Arguments.of("♠", SPADES));
        }

        @ParameterizedTest
        @MethodSource("providerForGetByString")
        public void happy(char suite, Suite expected) {
            assertEquals(expected, Suite.get(suite));
        }

        @ParameterizedTest
        @CsvSource(value = {
                "HandRule"
        })
        public void rainy(String rank) {
            assertThrows(IllegalStateException.class, () -> Rank.get(rank));
        }
    }

    Stream<Arguments> providerForToString() {
        return Stream.of(
                Arguments.of(HEARTS, "♥"),
                Arguments.of(DIAMONDS, "♦"),
                Arguments.of(CLUBS, "♣"),
                Arguments.of(SPADES, "♠"));
    }

    @ParameterizedTest
    @MethodSource("providerForToString")
    @DisplayName("A rank toString function returns a understandable string")
    void toString(Suite suite, String expected) {
        assertEquals(expected, suite.toString());
    }
}
