package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import java.util.List;
import java.util.Optional;

/** Fires when any single card has been answered correctly at least three times. */
public final class ConfidentAchievement implements Achievement {

    private static final int THRESHOLD = 3;

    @Override
    public String id() {
        return "CONFIDENT";
    }

    @Override
    public Optional<String> evaluate(List<Card> cards, RoundStats lastRound) {
        for (Card card : cards) {
            if (card.getCorrectCount() >= THRESHOLD) {
                return Optional.of("[Achievement] CONFIDENT — A card has been answered "
                    + "correctly " + card.getCorrectCount() + " times (threshold " + THRESHOLD + ").");
            }
        }
        return Optional.empty();
    }
}
