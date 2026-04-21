package edu.num.csa311.flashcard.organizer;

import edu.num.csa311.flashcard.model.Card;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RecentMistakesFirstSorterTest {

    @Test
    void wrongAnswersInPreviousRoundMoveToFrontStably() {
        Card a = new Card("a", "1");
        Card b = new Card("b", "2");
        Card c = new Card("c", "3");
        Card d = new Card("d", "4");

        // b and d were wrong in the previous round
        b.recordAnswer(false);
        b.rolloverRound();
        d.recordAnswer(false);
        d.rolloverRound();

        List<Card> input = Arrays.asList(a, b, c, d);
        List<Card> out = new RecentMistakesFirstSorter().organize(input);

        assertEquals(Arrays.asList(b, d, a, c), out);
    }

    @Test
    void noMistakesPreservesOrder() {
        Card a = new Card("a", "1");
        Card b = new Card("b", "2");
        Card c = new Card("c", "3");

        List<Card> input = Arrays.asList(a, b, c);
        List<Card> out = new RecentMistakesFirstSorter().organize(input);

        assertEquals(input, out);
    }

    @Test
    void currentRoundMistakesDoNotCountYet() {
        Card a = new Card("a", "1");
        Card b = new Card("b", "2");

        // wrong in current round, but not yet rolled over
        b.recordAnswer(false);

        List<Card> out = new RecentMistakesFirstSorter().organize(Arrays.asList(a, b));
        assertEquals(Arrays.asList(a, b), out);
    }
}
