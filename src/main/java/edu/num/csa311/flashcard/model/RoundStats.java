package edu.num.csa311.flashcard.model;

import java.time.Duration;

/**
 * Snapshot of what happened in one pass through the active deck.
 * Used by achievements to decide whether a reward should fire.
 */
public final class RoundStats {

    private final int cardsAsked;
    private final int correctAnswers;
    private final int wrongAnswers;
    private final Duration totalTime;

    public RoundStats(int cardsAsked, int correctAnswers, int wrongAnswers, Duration totalTime) {
        this.cardsAsked = cardsAsked;
        this.correctAnswers = correctAnswers;
        this.wrongAnswers = wrongAnswers;
        this.totalTime = totalTime;
    }

    public int getCardsAsked() {
        return cardsAsked;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getWrongAnswers() {
        return wrongAnswers;
    }

    public Duration getTotalTime() {
        return totalTime;
    }

    public double averageSecondsPerCard() {
        if (cardsAsked == 0) {
            return 0.0;
        }
        return totalTime.toMillis() / 1000.0 / cardsAsked;
    }

    public boolean isAllCorrect() {
        return cardsAsked > 0 && wrongAnswers == 0;
    }
}
