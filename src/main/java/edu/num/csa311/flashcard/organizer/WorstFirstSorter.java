package edu.num.csa311.flashcard.organizer;

import edu.num.csa311.flashcard.model.Card;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Orders cards by the number of wrong answers they have accumulated
 * (descending), so the cards the user struggles with most come first.
 * Ties keep the input order (stable sort).
 */
public final class WorstFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> copy = new ArrayList<>(cards);
        copy.sort(Comparator.comparingInt(Card::getWrongCount).reversed());
        return copy;
    }

    @Override
    public String name() {
        return "worst-first";
    }
}
