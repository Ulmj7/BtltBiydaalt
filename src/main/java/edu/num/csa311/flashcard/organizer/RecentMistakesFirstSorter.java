package edu.num.csa311.flashcard.organizer;

import edu.num.csa311.flashcard.model.Card;

import java.util.ArrayList;
import java.util.List;

/**
 * Places cards that were answered incorrectly in the previous round at the
 * beginning of the deck, keeping the relative order of both groups stable.
 */
public final class RecentMistakesFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> wrong = new ArrayList<>();
        List<Card> correct = new ArrayList<>();
        for (Card card : cards) {
            if (card.wasWrongInPreviousRound()) {
                wrong.add(card);
            } else {
                correct.add(card);
            }
        }
        List<Card> combined = new ArrayList<>(cards.size());
        combined.addAll(wrong);
        combined.addAll(correct);
        return combined;
    }

    @Override
    public String name() {
        return "recent-mistakes-first";
    }
}
