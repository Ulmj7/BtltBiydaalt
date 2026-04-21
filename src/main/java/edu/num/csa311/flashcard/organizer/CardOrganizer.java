package edu.num.csa311.flashcard.organizer;

import edu.num.csa311.flashcard.model.Card;

import java.util.List;

/**
 * Decides the order in which cards are presented to the user for a single
 * round. Implementations must not mutate the incoming list.
 */
public interface CardOrganizer {

    /**
     * Return a new list containing the given cards in the desired order.
     *
     * @param cards cards to order; never null
     * @return a new list of the same cards in the chosen order
     */
    List<Card> organize(List<Card> cards);

    /** Short identifier used for CLI selection (e.g. "random"). */
    String name();
}
