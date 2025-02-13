package org.kruijff.poker.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import static java.util.Arrays.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.kruijff.poker.domain.Util.*;

public class UtilTest {
    @ParameterizedTest
    @CsvSource (value = {
            "0:-1:0", "0:-1:0", "0:-2: 0", "0:-3: 0", "0:-4:0", "0:-5:0",
            "0: 0:1", "0: 1:0", "0: 2: 0", "0: 3: 0", "0: 4:0", "0: 5:0",
            "1: 0:1", "1: 1:1", "1: 2: 0", "1: 3: 0", "1: 4:0", "1: 5:0",
            "2: 0:1", "2: 1:2", "2: 2: 1", "2: 3: 0", "2: 4:0", "2: 5:0",
            "3: 0:1", "3: 1:3", "3: 2: 3", "3: 3: 1", "2: 3:0", "2: 5:0",
            "4: 0:1", "4: 1:4", "4: 2: 6", "4: 3: 4", "4: 4:1", "4: 5:0",
            "5: 0:1", "5: 1:5", "5: 2:10", "5: 3:10", "5: 4:5", "5: 5:1"
    }, delimiter = ':')
    void ncrTest(int n, int r, int expected) {
        BigInteger actual = Util.ncr(n, r);
        assertEquals(expected, actual.intValue());
    }

    @Test
    void nrc2Test() {
        BigInteger actual = Util.ncr(52, 20);
        BigInteger expected = BigInteger.valueOf(125994627894135L);
        assertEquals(expected, actual);
    }

    static Stream<Object> provideArraysForShuffle() {
        return Stream.of(
                Arguments.of((Object) new Integer[]{1, 2, 3, 4, 5}),
                Arguments.of((Object) new Integer[]{1, 1, 1, 1}),
                Arguments.of((Object) new Integer[]{1}),
                Arguments.of((Object) new Integer[]{}));
    }

    @ParameterizedTest
    @MethodSource ("provideArraysForShuffle")
    void testShuffleDoesNotChangeElements(Integer[] arr) {
        Integer[] shuffled = copyOf(arr, arr.length);
        shuffleArray(shuffled, 0, shuffled.length);
        assertEquals(new HashSet<>(asList(arr)), new HashSet<>(asList(shuffled)));
    }

    @ParameterizedTest
    @MethodSource ("provideArraysForShuffle")
    void testShuffleChangesOrderWhenPossible(Integer[] arr) {
        if (arr.length < 2)
            return;
        List<Integer> list = asList(arr);
        HashSet<Integer> map = new HashSet<>(list);
        if (map.size() < 2)
            return;
        Integer[] shuffled = copyOf(arr, arr.length);

        boolean changed = false;
        for (int i = 0; i < 10; i++) {
            shuffleArray(shuffled, 0, shuffled.length);
            if (!Arrays.equals(arr, shuffled)) {
                changed = true;
                break;
            }
        }

        assertTrue(changed, "Array order should change after shuffling.");
    }

    @ParameterizedTest
    @CsvSource(value={
            "4, 3, 123 124 134 234",
            "5, 2, 12 13 14 15 23 24 25 34 35 45",
            "6, 3, 123 124 125 126 134 135 136 145 146 156 234 235 236 245 246 256 345 346 356 456",
    })
    void testGenerateCombinations(int n, int r, String expected) {
        String[] split = expected.split(" ");
        Integer[] e = stream(split).map(Integer::valueOf).toArray(Integer[]::new);

        Integer[] arr = IntStream.range(1, n + 1).boxed().toArray(Integer[]::new);
        Function<Integer[], Integer> func = arr1 -> Stream.of(arr1)
                .reduce(0, (a, b) -> a * 10 + b);
        Integer[] actual = generateCombinations(arr, r, func);
        assertArrayEquals(e, actual);
    }
}
