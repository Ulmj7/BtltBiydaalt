package edu.num.csa311.flashcard.organizer;

import edu.num.csa311.flashcard.model.Card;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WorstFirstSorterTest {

    @Test
    void cardsWithMoreWrongAnswersComeFirst() {
        Card a = new Card("a", "1");
        Card b = new Card("b", "2");
        Card c = new Card("c", "3");

        for (int i = 0; i < 3; i++) {
            b.recordAnswer(false);
        }
        c.recordAnswer(false);

        List<Card> out = new WorstFirstSorter().organize(Arrays.asList(a, b, c));
        assertEquals(Arrays.asList(b, c, a), out);
    }
}
