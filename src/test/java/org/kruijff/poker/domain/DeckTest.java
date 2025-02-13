package org.kruijff.poker.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

public class DeckTest {
    @Test
    @DisplayName ("A default deck has all 52 cards")
    public void defaultDeck() {
        Deck deck = new Deck();
        Assertions.assertEquals(52, deck.size());
        for (Suite s : Suite.all())
            for (Rank r : Rank.values())
                assertTrue(deck.contains(Card.create(s, r)));
    }

    @Test
    @DisplayName ("A custom deck has only the specified cards")
    public void customDeck() {
        Deck deck = new Deck(
                Card.create(Suite.HEARTS, Rank.ACE),
                Card.create(Suite.HEARTS, Rank.KING),
                Card.create(Suite.HEARTS, Rank.QUEEN));
        Assertions.assertEquals(3, deck.size());
        for (Suite s : Suite.all())
            for (Rank r : Rank.values())
                if (s != Suite.HEARTS || r != Rank.ACE && r != Rank.KING && r != Rank.QUEEN)
                    assertFalse(deck.contains(Card.create(s, r)));
                else
                    assertTrue(deck.contains(Card.create(s, r)));
    }

    @ParameterizedTest
    @CsvSource({"1", "2", "3"})
    @DisplayName ("Cards can be drawn by specifying the amount")
    public void draws(int n) {
        Deck deck = new Deck();
        Hand actual = deck.draws(n);
        assertEquals(n, actual.size());
    }

    @Test
    @DisplayName ("Cards can be drawn by specifying the cards")
    public void drawBySpecification() {
        Deck deck = new Deck();
        Card[] cards = {
                Card.create(Suite.HEARTS, Rank.ACE),
                Card.create(Suite.DIAMONDS, Rank.ACE),
                Card.create(Suite.CLUBS, Rank.ACE),
                Card.create(Suite.SPADES, Rank.ACE)};
        Hand expected = Hand.create(cards);
        Hand actual = deck.draw(cards);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName ("Cards can't be drawn if there not in the deck")
    public void drawNotInDeck1() {
        assertThrows(IllegalArgumentException.class, () -> {
            Deck deck = new Deck(
                    Card.create(Suite.HEARTS, Rank.ACE),
                    Card.create(Suite.HEARTS, Rank.KING),
                    Card.create(Suite.HEARTS, Rank.QUEEN));
            deck.draw(Card.create(Suite.SPADES, Rank.ACE));
        });
    }

    @Test
    @DisplayName ("Cards can't be drawn if there not in the deck")
    public void drawNotInDeck2() {
        assertThrows(IllegalArgumentException.class, () -> {
            Deck deck = new Deck(
                    Card.create(Suite.HEARTS, Rank.ACE),
                    Card.create(Suite.HEARTS, Rank.KING),
                    Card.create(Suite.HEARTS, Rank.QUEEN));
            deck.draw(
                    Card.create(Suite.HEARTS, Rank.ACE),
                    Card.create(Suite.HEARTS, Rank.ACE));
        });
    }

    @Test
    @DisplayName ("Cards can't be drawn from a standard deck twice")
    public void drawnStandardDeckDouble() {
        assertThrows(IllegalArgumentException.class, () -> {
            Deck deck = new Deck();
            Card[] cards = {
                    Card.create(Suite.HEARTS, Rank.ACE),
                    Card.create(Suite.HEARTS, Rank.ACE)};
            deck.draw(cards);
        });
    }

    @Test
    @DisplayName ("Cards can be drawn double if there added twice to a deck")
    public void drawnAddedTwice() {
        Card[] cards = {
                Card.create(Suite.HEARTS, Rank.ACE),
                Card.create(Suite.HEARTS, Rank.ACE)};
        Deck deck = new Deck(cards);
        Hand expected = Hand.create(cards);
        Hand actual = deck.draw(cards);
        assertEquals(expected, actual);
    }

}
