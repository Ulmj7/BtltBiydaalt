package edu.num.csa311.flashcard.achievement;

import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AchievementManagerTest {

    @Test
    void correctAchievementFiresOnPerfectRound() {
        Card a = new Card("a", "1");
        Card b = new Card("b", "2");
        AchievementManager manager = new AchievementManager(Collections.singletonList(new CorrectAchievement()));

        RoundStats perfect = new RoundStats(2, 2, 0, Duration.ofSeconds(10));
        List<String> fired = manager.evaluate(Arrays.asList(a, b), perfect);

        assertEquals(1, fired.size());
        assertTrue(fired.get(0).contains("CORRECT"));
    }

    @Test
    void achievementFiresOnlyOnce() {
        AchievementManager manager = new AchievementManager(Collections.singletonList(new CorrectAchievement()));
        Card a = new Card("a", "1");
        RoundStats perfect = new RoundStats(1, 1, 0, Duration.ofSeconds(1));

        assertFalse(manager.evaluate(Collections.singletonList(a), perfect).isEmpty());
        assertTrue(manager.evaluate(Collections.singletonList(a), perfect).isEmpty());
    }

    @Test
    void repeatAchievementFiresWhenCardAskedOverFiveTimes() {
        Card a = new Card("a", "1");
        for (int i = 0; i < 6; i++) {
            a.recordAnswer(i % 2 == 0);
        }

        AchievementManager manager = new AchievementManager(Collections.singletonList(new RepeatAchievement()));
        List<String> fired = manager.evaluate(Collections.singletonList(a), null);
        assertEquals(1, fired.size());
        assertTrue(fired.get(0).contains("REPEAT"));
    }

    @Test
    void confidentAchievementFiresAtThreeCorrect() {
        Card a = new Card("a", "1");
        a.recordAnswer(true);
        a.recordAnswer(true);
        a.recordAnswer(true);

        AchievementManager manager = new AchievementManager(Collections.singletonList(new ConfidentAchievement()));
        List<String> fired = manager.evaluate(Collections.singletonList(a), null);
        assertEquals(1, fired.size());
        assertTrue(fired.get(0).contains("CONFIDENT"));
    }

    @Test
    void speedAchievementFiresWhenAverageUnderFiveSeconds() {
        Card a = new Card("a", "1");
        RoundStats fast = new RoundStats(2, 2, 0, Duration.ofSeconds(4));

        AchievementManager manager = new AchievementManager(Collections.singletonList(new SpeedAchievement()));
        List<String> fired = manager.evaluate(Collections.singletonList(a), fast);
        assertEquals(1, fired.size());
        assertTrue(fired.get(0).contains("SPEED"));
    }
}
