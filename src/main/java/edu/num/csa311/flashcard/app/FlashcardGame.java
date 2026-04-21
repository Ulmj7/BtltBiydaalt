package edu.num.csa311.flashcard.app;

import edu.num.csa311.flashcard.achievement.AchievementManager;
import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.model.RoundStats;
import edu.num.csa311.flashcard.organizer.CardOrganizer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Runs the interactive study loop: organise the deck, ask each card, record
 * results, check for achievements, repeat until every card has reached the
 * configured correct-answer target.
 */
public final class FlashcardGame {

    public static final class Config {
        private final int repetitions;
        private final CardOrganizer organizer;

        public Config(int repetitions, CardOrganizer organizer) {
            this.repetitions = repetitions;
            this.organizer = organizer;
        }

        public int getRepetitions() {
            return repetitions;
        }

        public CardOrganizer getOrganizer() {
            return organizer;
        }
    }

    private final List<Card> cards;
    private final Config config;
    private final AchievementManager achievements;
    private final BufferedReader in;
    private final PrintStream out;

    public FlashcardGame(List<Card> cards,
                         Config config,
                         AchievementManager achievements,
                         BufferedReader in,
                         PrintStream out) {
        this.cards = cards;
        this.config = config;
        this.achievements = achievements;
        this.in = in;
        this.out = out;
    }

    public int run() {
        printBanner();

        Map<Card, Integer> correctInSession = new HashMap<>();
        for (Card card : cards) {
            correctInSession.put(card, 0);
        }

        int roundNumber = 0;
        while (hasCardsLeft(correctInSession)) {
            roundNumber++;
            List<Card> pool = cardsStillNeedingPractice(correctInSession);
            List<Card> ordered = config.getOrganizer().organize(pool);

            out.println();
            out.println("===== Round " + roundNumber
                + " (" + config.getOrganizer().name() + ", "
                + ordered.size() + " cards) =====");

            RoundStats stats = runRound(ordered, correctInSession);
            if (stats == null) {
                return 0;
            }

            for (Card card : cards) {
                card.rolloverRound();
            }

            printRoundSummary(stats);

            List<String> newAchievements = achievements.evaluate(cards, stats);
            for (String message : newAchievements) {
                out.println(message);
            }
        }

        out.println();
        out.println("All cards learned. Well done!");
        return 0;
    }

    private RoundStats runRound(List<Card> ordered, Map<Card, Integer> correctInSession) {
        int asked = 0;
        int correctAnswers = 0;
        int wrongAnswers = 0;
        Instant start = Instant.now();

        for (int i = 0; i < ordered.size(); i++) {
            Card card = ordered.get(i);
            out.println();
            out.println("Card " + (i + 1) + " / " + ordered.size() + ":");
            out.print(card.getQuestion() + " > ");

            String response;
            try {
                response = in.readLine();
            } catch (IOException ioe) {
                out.println();
                out.println("Input error: " + ioe.getMessage());
                return null;
            }
            if (response == null || response.trim().equalsIgnoreCase(":q")) {
                out.println();
                out.println("Session ended early. See you soon!");
                return null;
            }

            boolean correct = response.trim().equalsIgnoreCase(card.getAnswer().trim());
            card.recordAnswer(correct);
            asked++;
            if (correct) {
                correctAnswers++;
                out.println("  Correct.");
                int seen = correctInSession.getOrDefault(card, 0) + 1;
                correctInSession.put(card, seen);
            } else {
                wrongAnswers++;
                out.println("  Wrong. Answer: " + card.getAnswer());
                correctInSession.put(card, 0);
            }
        }

        return new RoundStats(asked, correctAnswers, wrongAnswers, Duration.between(start, Instant.now()));
    }

    private boolean hasCardsLeft(Map<Card, Integer> correctInSession) {
        for (Card card : cards) {
            if (correctInSession.getOrDefault(card, 0) < config.getRepetitions()) {
                return true;
            }
        }
        return false;
    }

    private List<Card> cardsStillNeedingPractice(Map<Card, Integer> correctInSession) {
        List<Card> remaining = new ArrayList<>();
        for (Card card : cards) {
            if (correctInSession.getOrDefault(card, 0) < config.getRepetitions()) {
                remaining.add(card);
            }
        }
        return remaining;
    }

    private void printBanner() {
        out.println("============================");
        out.println(" Flashcard CLI");
        out.println(" Loaded " + cards.size() + " cards.");
        out.println(" Order: " + config.getOrganizer().name());
        out.println(" Repetitions required: " + config.getRepetitions());
        out.println(" Type :q to quit mid-session.");
        out.println("============================");
    }

    private void printRoundSummary(RoundStats stats) {
        out.println();
        out.println(String.format(Locale.ROOT,
            "Round summary: %d asked, %d correct, %d wrong, avg %.2fs/card.",
            stats.getCardsAsked(),
            stats.getCorrectAnswers(),
            stats.getWrongAnswers(),
            stats.averageSecondsPerCard()));
    }
}
