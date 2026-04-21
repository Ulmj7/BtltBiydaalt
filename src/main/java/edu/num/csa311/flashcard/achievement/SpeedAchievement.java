package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import java.util.List;
import java.util.Optional;

/** Fires when the average answer time in a round drops below five seconds. */
public final class SpeedAchievement implements Achievement {

    private static final double THRESHOLD_SECONDS = 5.0;

    @Override
    public String id() {
        return "SPEED";
    }

    @Override
    public Optional<String> evaluate(List<Card> cards, RoundStats lastRound) {
        if (lastRound == null || lastRound.getCardsAsked() == 0) {
            return Optional.empty();
        }
        if (lastRound.averageSecondsPerCard() < THRESHOLD_SECONDS) {
            return Optional.of(String.format(
                "[Achievement] SPEED — Average response %.2fs/card is under %.0fs.",
                lastRound.averageSecondsPerCard(), THRESHOLD_SECONDS));
        }
        return Optional.empty();
    }
}
