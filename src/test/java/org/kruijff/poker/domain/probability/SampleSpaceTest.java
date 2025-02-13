package org.kruijff.poker.domain.probability;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.kruijff.poker.domain.*;

import static org.junit.jupiter.api.Assertions.*;

public class SampleSpaceTest {
    @ParameterizedTest
    @CsvSource (value = {
            "0, 133784560",
            "1,  18009460",
            "2,   2118760",
            "3,    211876",
            "4,     17296",
            "5,      1081",
            "6,        46",
            "7,         1",
    })
    @DisplayName ("The sample space for  the given draw cards is correct")
    public void test(int draws, int expected) {
        Deck deck = new Deck();
        SampleSpace sampleSpace = new SampleSpace(deck, 7);
        Hand hand = deck.draws(draws);
        int actual = sampleSpace.sampleSpace(hand);
        assertEquals(expected, actual);
    }
}
