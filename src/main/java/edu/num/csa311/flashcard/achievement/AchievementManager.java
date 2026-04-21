package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Evaluates all registered achievements after each round and remembers which
 * ones have already been awarded so the user does not see the same reward
 * message twice.
 */
public final class AchievementManager {

    private final List<Achievement> achievements;
    private final Set<String> alreadyAwarded = new HashSet<>();

    public AchievementManager(List<Achievement> achievements) {
        this.achievements = new ArrayList<>(achievements);
    }

    public static AchievementManager withDefaults() {
        return new AchievementManager(Arrays.asList(
            new SpeedAchievement(),
            new CorrectAchievement(),
            new RepeatAchievement(),
            new ConfidentAchievement()));
    }

    /**
     * Evaluate each not-yet-awarded achievement against the current state and
     * return the messages that newly fired this round.
     */
    public List<String> evaluate(List<Card> cards, RoundStats lastRound) {
        List<String> fired = new ArrayList<>();
        for (Achievement achievement : achievements) {
            if (alreadyAwarded.contains(achievement.id())) {
                continue;
            }
            Optional<String> message = achievement.evaluate(cards, lastRound);
            if (message.isPresent()) {
                alreadyAwarded.add(achievement.id());
                fired.add(message.get());
            }
        }
        return fired;
    }
}
