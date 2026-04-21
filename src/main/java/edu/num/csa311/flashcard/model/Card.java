package edu.num.csa311.flashcard.model;

import java.util.Objects;

/**
 * A single flashcard plus mutable study state kept in memory for the session.
 * The state fields (correctCount, wrongCount, ...) are used by sorters and
 * achievements to decide ordering and to trigger rewards.
 */
public final class Card {

    private final String originalQuestion;
    private final String originalAnswer;

    private boolean inverted;

    private int correctCount;
    private int wrongCount;
    private int timesAsked;

    private boolean wrongInCurrentRound;
    private boolean wrongInPreviousRound;

    public Card(String originalQuestion, String originalAnswer) {
        this.originalQuestion = Objects.requireNonNull(originalQuestion, "question");
        this.originalAnswer = Objects.requireNonNull(originalAnswer, "answer");
    }

    public String getQuestion() {
        return inverted ? originalAnswer : originalQuestion;
    }

    public String getAnswer() {
        return inverted ? originalQuestion : originalAnswer;
    }

    public void setInverted(boolean inverted) {
        this.inverted = inverted;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getWrongCount() {
        return wrongCount;
    }

    public int getTimesAsked() {
        return timesAsked;
    }

    public boolean wasWrongInPreviousRound() {
        return wrongInPreviousRound;
    }

    public boolean wasWrongInCurrentRound() {
        return wrongInCurrentRound;
    }

    public void recordAnswer(boolean correct) {
        timesAsked++;
        if (correct) {
            correctCount++;
        } else {
            wrongCount++;
            wrongInCurrentRound = true;
        }
    }

    /**
     * Promote the current-round mistake flag to "previous round" so that the
     * RecentMistakesFirstSorter can use it when ordering the next pass.
     */
    public void rolloverRound() {
        wrongInPreviousRound = wrongInCurrentRound;
        wrongInCurrentRound = false;
    }

    @Override
    public String toString() {
        return "Card{q=" + originalQuestion + ", a=" + originalAnswer + "}";
    }
}
