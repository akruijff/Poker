package org.kruijff.poker.domain.probability;

import org.kruijff.poker.domain.*;

public class SampleSpace {
    private final int deckSize;
    private final int maximumDraws;

    public SampleSpace(Deck deck, int maximumDraws) {
        this.deckSize = deck.size();
        this.maximumDraws = maximumDraws;
    }

    public int sampleSpace(Hand hand) {
        return Util.ncr(deckSize - hand.size(), maximumDraws - hand.size()).intValue();
    }
}
