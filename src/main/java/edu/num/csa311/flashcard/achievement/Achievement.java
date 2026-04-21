package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import java.util.List;
import java.util.Optional;

/**
 * An achievement watches the game state and, when its condition is met,
 * returns a message to display to the user.
 *
 * <p>Implementations are expected to be stateless with respect to each
 * evaluation call — the {@link AchievementManager} decides when to re-evaluate
 * and prevents a given reward from firing more than once.</p>
 */
public interface Achievement {

    /** Stable id used to prevent double-awarding. */
    String id();

    /**
     * Evaluate the achievement. Returns a human-readable award message when
     * the condition is satisfied, or {@link Optional#empty()} otherwise.
     */
    Optional<String> evaluate(List<Card> cards, RoundStats lastRound);
}
