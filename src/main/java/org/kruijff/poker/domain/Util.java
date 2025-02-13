package org.kruijff.poker.domain;

import org.javatuples.*;

import java.lang.reflect.*;
import java.math.*;
import java.util.*;
import java.util.function.*;

import static java.util.Arrays.copyOf;

public class Util {
    private static final int MAX_CACHE_SIZE = 1000;

    private static final Map<Pair<Long, Long>, BigInteger> ncrCache = new LinkedHashMap<>() {
        @Override
        protected boolean removeEldestEntry(Map.Entry<Pair<Long, Long>, BigInteger> eldest) {
            return ncrCache.size() > MAX_CACHE_SIZE;
        }
    };

    static public BigInteger ncr(long n, long r) {
        if (r < 0 || r > n)
            return BigInteger.ZERO;
        if (r == n || r == 0)
            return BigInteger.ONE;

        Pair<Long, Long> key = new Pair<>(n, r);
        if (ncrCache.containsKey(key))
            return ncrCache.get(key);

        long min = Math.min(r, n - r);
        long max = Math.max(r, n - r);
        BigInteger counter = multiplier(max + 1, n);
        BigInteger divider = multiplier(1, min);
        BigInteger result = counter.divide(divider);
        ncrCache.put(key, result);
        return result;
    }

    static private BigInteger multiplier(long startInclusive, long endInclusive) {
        BigInteger result = BigInteger.ONE;
        for (long i = startInclusive; i <= endInclusive; ++i)
            result = result.multiply(BigInteger.valueOf(i));
        return result;
    }

    public  static <T, R> R[] generateCombinations(T[] arr, int r, Function<T[], R> func) {
        return generateCombinations(arr, r, func, func.apply(copyOf(arr, r)).getClass());
    }

    public static <T, R> R[] generateCombinations(T[] arr, int r, Function<T[], R> func, Class<?> clazz) {
        int n = arr.length;
        R[] result = (R[]) Array.newInstance(clazz, ncr(arr.length, r).intValue());

        int[] indices = new int[r];
        for (int i = 0; i < r; i++) {
            indices[i] = i;
        }

        int count = 0;
        while (true) {
            T[] combination = (T[]) Array.newInstance(arr.getClass().getComponentType(), r);
            for (int i = 0; i < r; i++) {
                combination[i] = arr[indices[i]];
            }
            result[count++] = func.apply(combination);

            int i;
            for (i = r - 1; i >= 0 && indices[i] == n - r + i; i--) ;

            if (i < 0) {
                break;
            }

            indices[i]++;
            for (int j = i + 1; j < r; j++) {
                indices[j] = indices[j - 1] + 1;
            }
        }
        return result;
    }

    private static <T, R> R convertToCombination(T[] arr, int r, Function<T[], R> func, int[] indices) {
        T[] combination = (T[]) Array.newInstance(arr.getClass().getComponentType(), r);
        for (int i = 0; i < r; ++i)
            combination[i] = arr[indices[i]];
        return func.apply(combination);
    }

    private static int firstFirstChangeableIndex(int[] indices, int r) {
        int i;
        for (i = indices.length - 1; i >= 0 && indices[i] == indices.length - r + i; --i);
        return i;
    }

    private static void increaseIndices(int r, int[] indices, int i) {
        ++indices[i];
        for (int j = i + 1; j < r; j++)
            indices[j] = indices[j - 1] + 1;
    }

    private static int[] firstCombinationIndices(int r) {
        int[] indices = new int[r];
        for (int i = 0; i < r; i++)
            indices[i] = i;
        return indices;
    }

    public static <K> Map<K, Integer> countBy(Function<Card, K> classifier, Card... cards) {
        Map<K, Integer> counts = new HashMap<>();
        for (Card c : cards) {
            K r = classifier.apply(c);
            counts.put(r, counts.getOrDefault(r, 0) + 1);
        }
        return counts;
    }

    static <T> void shuffleArray(T[] arr, int fromInclusive, int toExclusive) {
        Random random = new Random();
        for (int i = fromInclusive; i < toExclusive; ++i) {
            int j = random.nextInt(i + 1);
            T e = arr[j];
            arr[j] = arr[i];
            arr[i] = e;
        }
    }

    public static String toString(Object[] arr, String delimiter) {
        if (arr == null)
            return "null";

        int max = arr.length - 1;
        if (max == -1)
            return "[]";

        StringBuilder b = new StringBuilder();
        b.append('[');
        for (int i = 0; ; ++i) {
            b.append(arr[i]);
            if (i == max)
                return b.append(']').toString();
            b.append(delimiter);
        }
    }
}
