package org.kruijff.poker.domain.probability;

import org.kruijff.poker.domain.*;

import java.util.*;

public interface Frequency {
    default Result freq(Hand hand, Key key, int expected) {
        hand = hand.sort();
        Result frequency = new Result();
        for (Pattern p : getPatterns())
            frequency.put(p.key(), p.freq(hand, key, expected));
        return frequency;
    }

    Pattern[] getPatterns() ;

    interface Pattern {
        Key key();

        int freq(Hand hand, Key key, int expected);
    }

    class FixedValuePattern implements Pattern {
        private final int value;
        private final Rank[] ranks;

        public FixedValuePattern(int value, Rank... ranks) {
            this.value = value;
            this.ranks = ranks;
        }

        @Override
        public Key key() {
            return Key.create(ranks);
        }

        @Override
        public int freq(Hand hand, Key key, int expected) {
            return value;
        }

        public Rank[] ranks() {
            return ranks;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (FixedValuePattern) obj;
            return Objects.equals(this.ranks, that.ranks);
        }

        @Override
        public int hashCode() {
            return Objects.hash(ranks);
        }

        @Override
        public String toString() {
            return "FixedValuePattern[" +
                    "ranks=" + ranks + ']';
        }
    }

    interface Key {
        Rank rank(int index);

        Rank[] ranks();

        static Key create(Rank... ranks) {
            return new DefaultKeyImp(ranks);
        }
    }

    class Result {
        private final Map<Key, Integer> map = new HashMap<>();

        public void put(Key key, int value) {
            map.put(key, value);
        }

        public int get(Key key) {
            return map.get(key);
        }

        public long total() {
            long sum = 0;
            for (int v : map.values())
                sum += v;
            return sum;
        }

        public Set<Map.Entry<Key, Integer>> entrySet() {
            return map.entrySet();
        }

        public Set<Key> keySet() {
            return map.keySet();
        }

        public Collection<Integer> values() {
            return map.values();
        }
    }

    record DefaultKeyImp(Rank... ranks) implements Key {
        @Override
        public Rank rank(int index) {
            return ranks[index];
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (DefaultKeyImp) obj;
            return Arrays.equals(this.ranks, that.ranks);
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(ranks);
        }

        @Override
        public String toString() {
            return "Key" + Arrays.toString(ranks);
        }
    }
}
