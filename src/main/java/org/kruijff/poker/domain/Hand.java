package org.kruijff.poker.domain;

import org.kruijff.poker.domain.evaluation.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import static java.util.Arrays.*;

public class Hand implements Comparable<Hand>, Iterable<Card> {
    private final Card[] cards;

    public static Hand create(Card... cards) {
        return new Hand(cards);
    }

    private Hand(Card... cards) {
        this.cards = cards;
    }

    public boolean isEmpty() {
        return cards.length == 0;
    }

    public int size() {
        return cards.length;
    }

    public Hand add(Hand hand) {
        return add(hand.cards);
    }

    public Hand add(Card... cards) {
        Card[] result = new Card[this.cards.length + cards.length];
        System.arraycopy(this.cards, 0, result, 0, this.cards.length);
        System.arraycopy(cards, 0, result, this.cards.length, cards.length);
        return new Hand(result);
    }

    public Card card(int index) {
        return cards[index];
    }

    public Card[] cards() {
        Card[] result = new Card[this.cards.length];
        System.arraycopy(this.cards, 0, result, 0, this.cards.length);
        return result;
    }

    public Hand range(int fromInclusive) {
        return range(fromInclusive, cards.length);
    }

    public Hand range(int fromInclusive, int toExclusive) {
        Card[] arr = new Card[toExclusive - fromInclusive];
        System.arraycopy(cards, fromInclusive, arr, 0, arr.length);
        return new Hand(arr);
    }

    public boolean containsAll(Hand hand) {
        return containsAll(hand.cards);
    }

    public boolean containsAll(Card... cards) {
        for (Card a : cards)
            if (!anyMatches(a))
                return false;
        return true;
    }

    public boolean containsNone(Hand hand) {
        return containsNone(hand.cards);
    }

    public boolean containsNone(Card... cards) {
        for (Card a : cards)
            if (anyMatches(a))
                return false;
        return true;
    }

    public boolean anyMatches(Card card) {
        for (Card c : cards)
            if (card.equals(c))
                return true;
        return false;
    }

    public boolean allMatches(Predicate<Card> predicate) {
        for (Card c : cards)
            if (!predicate.test(c))
                return false;
        return true;
    }

    public boolean anyMatches(Predicate<Card> predicate) {
        for (Card c : cards)
            if (predicate.test(c))
                return true;
        return false;
    }

    public boolean noneMatches(Predicate<Card> predicate) {
        for (Card c : cards)
            if (predicate.test(c))
                return false;
        return true;
    }

    public Hand sort() {
        return sort(Comparator.naturalOrder());
    }

    public Hand sort(Comparator<Card> comparator) {
        Card[] arr = new Card[cards.length];
        System.arraycopy(cards, 0, arr, 0, cards.length);
        Arrays.sort(arr, comparator);
        return new Hand(arr);
    }

    public Hand filter(Predicate<Card> predicate) {
        Card[] arr = new Card[cards.length];
        int i = -1;
        for (Card c : cards)
            if (predicate.test(c))
                arr[++i] = c;
        return new Hand(copyOf(arr, ++i));
    }

    @SafeVarargs
    public final Hand[] filter(Predicate<Card>... predicates) {
        Hand[] results = new Hand[predicates.length];
        Card[] arr = new Card[cards.length];
        int i = -1;
        for (Predicate<Card> p : predicates) {
            int j = -1;
            for (Card c : cards)
                if (p.test(c))
                    arr[++j] = c;
            results[++i] = new Hand(copyOf(arr, ++j));
        }
        return results;
    }

    public Hand diff(Hand other) {
        Card[] arr = new Card[cards.length];
        int n = -1;
        for (Card c : cards)
            if (!other.anyMatches(c))
                arr[++n] = c;
        return Hand.create(Arrays.copyOf(arr, ++n));
    }

    public Hand same(Hand other) {
        Card[] arr = new Card[cards.length];
        int n = -1;
        for (Card c : cards)
            if (other.anyMatches(c))
                arr[++n] = c;
        return Hand.create(Arrays.copyOf(arr, ++n));
    }

    public int count(Predicate<Card> predicate) {
        int counter = 0;
        for (Card c : cards)
            if (predicate.test(c))
                ++counter;
        return counter;
    }

    public <K> Map<K, Integer> countBy(Function<Card, K> classifier) {
        return Util.countBy(classifier, cards);
    }

    public <K> Map<K, Integer> countBy(Function<Card, K> classifier, Predicate<Card> predicate) {
        Map<K, Integer> map = new HashMap<>();
        for (Card c : cards)
            if (predicate.test(c)) {
                K k = classifier.apply(c);
                map.put(k, map.getOrDefault(k, 0) + 1);
            }
        return map;
    }

    @Override
    public Iterator<Card> iterator() {
        return new Iterator<>() {
            private int i = 0;

            @Override
            public boolean hasNext() {
                return i < cards.length;
            }

            @Override
            public Card next() {
                return cards[i++];
            }
        };
    }

    public Stream<Card> stream() {
        return Arrays.stream(cards);
    }

    public HandValue evaluate() {
        return new Evaluator().evaluate(this);
    }

    @Override
    public int compareTo(Hand other) {
        return compare(cards, other.cards);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Hand hand)) return false;
        return Objects.deepEquals(cards, hand.cards);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(cards);
    }

    @Override
    public String toString() {
        return Card.toString(cards);
    }
}
