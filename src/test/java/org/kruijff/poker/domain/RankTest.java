package org.kruijff.poker.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.util.stream.*;

import static java.util.Arrays.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.kruijff.poker.domain.Rank.*;

@TestInstance (TestInstance.Lifecycle.PER_CLASS)
@Nested
class RankTest {
    private static Rank[] createRanks(String expected) {
        return expected == null ? new Rank[0] : Rank.get(expected, ":");
    }

    @Nested
    @TestInstance (TestInstance.Lifecycle.PER_CLASS)
    class GetMultipleByString {
        Stream<Arguments> providerForGetByString() {
            return Stream.of(
                    Arguments.of("A:K:Q:J:T", new Rank[]{ACE, Rank.KING, Rank.QUEEN, Rank.JACK, Rank.TEN}),
                    Arguments.of("10:9:8:7:6", new Rank[]{Rank.TEN, Rank.NINE, Rank.EIGHT, Rank.SEVEN, Rank.SIX}),
                    Arguments.of("5:4:3:2", new Rank[]{Rank.FIVE, Rank.FOUR, Rank.THREE, Rank.TWO}));
        }

        @ParameterizedTest
        @MethodSource("providerForGetByString")
        public void happy(String ranks, Rank[] expected) {
            assertArrayEquals(expected, Rank.get(ranks, ":"));
        }

        @ParameterizedTest
        @CsvSource(value = {
                "A:HandRule"
        })
        public void rainy(String ranks) {
            assertThrows(IllegalStateException.class, () -> Rank.get(ranks, ":"));
        }
    }

    @TestInstance (TestInstance.Lifecycle.PER_CLASS)
    @Nested
    class GetByString {
        Stream<Arguments> providerForGetByString() {
            return Stream.of(
                    Arguments.of("A", ACE),
                    Arguments.of("K", Rank.KING),
                    Arguments.of("Q", Rank.QUEEN),
                    Arguments.of("J", Rank.JACK),
                    Arguments.of("T", Rank.TEN),
                    Arguments.of("10", Rank.TEN),
                    Arguments.of("9", Rank.NINE),
                    Arguments.of("8", Rank.EIGHT),
                    Arguments.of("7", Rank.SEVEN),
                    Arguments.of("6", Rank.SIX),
                    Arguments.of("5", Rank.FIVE),
                    Arguments.of("4", Rank.FOUR),
                    Arguments.of("3", Rank.THREE),
                    Arguments.of("2", Rank.TWO));
        }

        @ParameterizedTest
        @MethodSource("providerForGetByString")
        public void happy(String rank, Rank expected) {
            assertEquals(expected, Rank.get(rank));
        }

        @ParameterizedTest
        @CsvSource(value = {
                "HandRule"
        })
        public void rainy(String rank) {
            assertThrows(IllegalStateException.class, () -> Rank.get(rank));
        }
    }

    Stream<Arguments> providerForPrevious() {
        return Stream.of(
                Arguments.of(TWO, ACE),
                Arguments.of(THREE, TWO),
                Arguments.of(FOUR, THREE),
                Arguments.of(FIVE, FOUR),
                Arguments.of(SIX, FIVE),
                Arguments.of(SEVEN, SIX),
                Arguments.of(EIGHT, SEVEN),
                Arguments.of(NINE, EIGHT),
                Arguments.of(TEN, NINE),
                Arguments.of(JACK, TEN),
                Arguments.of(QUEEN, JACK),
                Arguments.of(KING, QUEEN),
                Arguments.of(ACE, KING));
    }

    @ParameterizedTest
    @MethodSource("providerForPrevious")
    public void previous(Rank rank, Rank expected) {
        assertEquals(expected, rank.previous());
    }

    Stream<Arguments> providerForNext() {
        return Stream.of(
                Arguments.of(ACE, TWO),
                Arguments.of(TWO, THREE),
                Arguments.of(THREE, FOUR),
                Arguments.of(FOUR, FIVE),
                Arguments.of(FIVE, SIX),
                Arguments.of(SIX, SEVEN),
                Arguments.of(SEVEN, EIGHT),
                Arguments.of(EIGHT, NINE),
                Arguments.of(NINE, TEN),
                Arguments.of(TEN, JACK),
                Arguments.of(JACK, QUEEN),
                Arguments.of(QUEEN, KING),
                Arguments.of(KING, ACE));
    }

    @ParameterizedTest
    @MethodSource("providerForNext")
    public void next(Rank rank, Rank expected) {
        assertEquals(expected, rank.next());
    }

    @ParameterizedTest
    @CsvSource (value = {
            "A, A, A:2:3:4:5:6:7:8:9:10:J:Q:K:A",
            "2, A, 2:3:4:5:6:7:8:9:10:J:Q:K:A",
            "A, K, A:2:3:4:5:6:7:8:9:10:J:Q:K",
            "2, K, 2:3:4:5:6:7:8:9:10:J:Q:K",
            "A, 9, A:2:3:4:5:6:7:8:9",
            "5, 10, 5:6:7:8:9:10",
            "3, 2, ",
    })
    public void range(String from, String to, String expected) {
        Rank f = Rank.get(from);
        Rank t = Rank.get(to);
        Rank[] arr = createRanks(expected);
        Rank[] actual = Rank.range(f, t);
        assertArrayEquals(arr, actual);
    }

    @Nested
    class IsWithin {
        @ParameterizedTest
        @CsvSource (value = {
                "A, A, A",
                "2, 4, 2",
                "2, 4, 4",
        })
        public void happy(String from, String to, String rank) {
            Rank f = Rank.get(from);
            Rank t = Rank.get(to);
            Rank r = Rank.get(rank);
            assertTrue(r.isWithin(f, t));
        }

        @ParameterizedTest
        @CsvSource (value = {
                "2, K, A",
                "3, A, 2",
                "A, Q, K",
        })
        public void rainy(String from, String to, String rank) {
            Rank f = Rank.get(from);
            Rank t = Rank.get(to);
            Rank r = Rank.get(rank);
            assertFalse(r.isWithin(f, t));
        }
    }

    Stream<Arguments> providerForToString() {
        return Stream.of(
                Arguments.of(TWO, "2"),
                Arguments.of(THREE, "3"),
                Arguments.of(FOUR, "4"),
                Arguments.of(FIVE, "5"),
                Arguments.of(SIX, "6"),
                Arguments.of(SEVEN, "7"),
                Arguments.of(EIGHT, "8"),
                Arguments.of(NINE, "9"),
                Arguments.of(TEN, "10"),
                Arguments.of(JACK, "J"),
                Arguments.of(QUEEN, "Q"),
                Arguments.of(KING, "K"),
                Arguments.of(ACE, "A"));
    }

    @ParameterizedTest
    @CsvSource (value = {
            "A:K:Q:J:10:9:8:7:6:5:4:3:2, 2:3:4:5:6:7:8:9:10:J:Q:K:A",
            "2:3:4:5:6:7:8:9:10:J:Q:K:A, 2:3:4:5:6:7:8:9:10:J:Q:K:A",
    })
    void sorting(String ranks, String expected) {
        Rank[] arr = Rank.get(ranks, ":");
        Rank[] e = Rank.get(expected, ":");
        sort(arr);
        assertArrayEquals(e, arr);
    }

    @ParameterizedTest
    @MethodSource("providerForToString")
    @DisplayName("A cards toString function returns a string it can accept for it's creation")
    void toString(Rank rank, String expected) {
        assertEquals(expected, rank.toString());
    }
}
