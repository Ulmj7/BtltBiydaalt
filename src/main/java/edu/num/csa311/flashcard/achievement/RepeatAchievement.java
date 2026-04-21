package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import java.util.List;
import java.util.Optional;

/** Fires when any single card has been asked more than five times in total. */
public final class RepeatAchievement implements Achievement {

    private static final int THRESHOLD = 5;

    @Override
    public String id() {
        return "REPEAT";
    }

    @Override
    public Optional<String> evaluate(List<Card> cards, RoundStats lastRound) {
        for (Card card : cards) {
            if (card.getTimesAsked() > THRESHOLD) {
                return Optional.of("[Achievement] REPEAT — A card has been asked "
                    + card.getTimesAsked() + " times (threshold " + THRESHOLD + ").");
            }
        }
        return Optional.empty();
    }
}
