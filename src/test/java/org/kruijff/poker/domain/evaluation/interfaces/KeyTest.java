package org.kruijff.poker.domain.evaluation.interfaces;

import org.junit.jupiter.api.*;
import org.kruijff.poker.domain.*;
import org.kruijff.poker.domain.probability.*;

import static org.junit.jupiter.api.Assertions.*;

public class KeyTest {
    private Frequency.Key a;
    private Frequency.Key b;

    @BeforeEach
    void setUp() {
        a = Frequency.Key.create(Rank.ACE, Rank.EIGHT);
        b = Frequency.Key.create(Rank.ACE, Rank.EIGHT);
    }

    @AfterEach
    void tearDown() {
        a = b = null;
    }

    @Test
    void equalsTest() {
        assertEquals(a, b);
    }

    @Test
    void hashCodeTest() {
        assertEquals(a.hashCode(), b.hashCode());
    }
}
