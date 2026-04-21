package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import java.util.List;
import java.util.Optional;

/** Fires when every card in the most recent round was answered correctly. */
public final class CorrectAchievement implements Achievement {

    @Override
    public String id() {
        return "CORRECT";
    }

    @Override
    public Optional<String> evaluate(List<Card> cards, RoundStats lastRound) {
        if (lastRound == null || !lastRound.isAllCorrect()) {
            return Optional.empty();
        }
        return Optional.of("[Achievement] CORRECT — All "
            + lastRound.getCardsAsked() + " cards answered correctly in the last round.");
    }
}
