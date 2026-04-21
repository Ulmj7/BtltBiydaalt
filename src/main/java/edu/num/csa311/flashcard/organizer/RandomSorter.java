package edu.num.csa311.flashcard.organizer;

import edu.num.csa311.flashcard.model.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class RandomSorter implements CardOrganizer {

    private final Random random;

    public RandomSorter() {
        this(new Random());
    }

    public RandomSorter(Random random) {
        this.random = random;
    }

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> copy = new ArrayList<>(cards);
        Collections.shuffle(copy, random);
        return copy;
    }

    @Override
    public String name() {
        return "random";
    }
}
