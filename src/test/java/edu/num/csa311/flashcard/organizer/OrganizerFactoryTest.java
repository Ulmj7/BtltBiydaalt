package edu.num.csa311.flashcard.organizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrganizerFactoryTest {

    @Test
    void knownNamesReturnMatchingImplementations() {
        assertTrue(OrganizerFactory.create("random") instanceof RandomSorter);
        assertTrue(OrganizerFactory.create("worst-first") instanceof WorstFirstSorter);
        assertTrue(OrganizerFactory.create("recent-mistakes-first") instanceof RecentMistakesFirstSorter);
    }

    @Test
    void nullDefaultsToRandom() {
        assertEquals("random", OrganizerFactory.create(null).name());
    }

    @Test
    void unknownOrderThrows() {
        assertThrows(IllegalArgumentException.class, () -> OrganizerFactory.create("nope"));
    }
}
