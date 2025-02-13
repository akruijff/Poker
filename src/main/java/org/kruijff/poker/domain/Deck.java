package org.kruijff.poker.domain;

import java.util.*;

import static java.util.function.Function.*;
import static org.kruijff.poker.domain.Util.*;

public class Deck {
    private int index = 0;
    private int size;
    private final Card[] cards;

    private static Card[] createCards() {
        Card[] cards = new Card[52];
        int i = -1;
        for (Suite s : Suite.all())
            for (Rank r : Rank.values())
                cards[++i] = Card.create(s, r);
        return cards;
    }

    public Deck() {
        this(createCards());
    }

    public Deck(Card... arr) {
        this.cards = Arrays.copyOf(arr, arr.length);
        size = arr.length;
    }

    public int size() {
        return size;
    }

    public void shuffle() {
        Util.shuffleArray(cards, index, index + size);
    }

    private boolean containsAll(Card... arr) {
        for (Card c : arr)
            if (!contains(c))
                return false;
        return true;
    }

    public boolean contains(Card card) {
        for (int i = index; i < cards.length; ++i)
            if (cards[i].equals(card))
                return true;
        return false;
    }

    public Hand draws(int n) {
        Card[] cards = new Card[n];
        System.arraycopy(this.cards, 0, cards, 0, n);
        System.arraycopy(this.cards, n, this.cards, 0, size -= n);
        index += n;
        return Hand.create(cards);
    }

    public Hand draw(Card... arr) {
        if (!containsAll(arr))
            throw new IllegalArgumentException("Not all cards are in the deck: " + Arrays.toString(arr));

        Card[] missingCards = filterMissingCards(arr);
        if (missingCards.length > 0)
            throw new IllegalArgumentException("Not all cards are in the deck in the required amount: " + Arrays.toString(missingCards));

        removeAll(arr);
        return Hand.create(arr);
    }

    private void removeAll(Card[] arr) {
        for (Card c : arr)
            remove(c);
    }

    private void remove(Card card) {
        remove(indexOf(card));
    }

    private int indexOf(Card card) {
        for (int i = index; i < size; ++i)
            if (cards[i].equals(card))
                return i;
        throw new IllegalArgumentException("Card not found: " + card);
    }

    private void remove(int index) {
        System.arraycopy(cards, index + 1, cards, index, --size - index);
    }

    private Card[] filterMissingCards(Card... cards) {
        Map<Card, Integer> otherRankCount = countBy(identity(), cards);
        Map<Card, Integer> thisRankCounts = countBy(identity(), this.cards);
        int i = -1;
        Card[] arr = new Card[otherRankCount.size()];
        for (Map.Entry<Card, Integer> e : otherRankCount.entrySet())
            if (e.getValue() > thisRankCounts.getOrDefault(e.getKey(), 0))
                arr[++i] = e.getKey();
        return Arrays.copyOf(arr, ++i);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Deck deck)) return false;
        return Objects.deepEquals(cards, deck.cards);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(cards);
    }

    @Override
    public String toString() {
        return "Deck{" +
                "index=" + index +
                ", size=" + size +
                ", arr=" + Arrays.toString(cards) +
                '}';
    }
}
