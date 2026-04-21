package edu.num.csa311.flashcard.organizer;

import java.util.Arrays;
import java.util.List;

/**
 * Maps the --order CLI value to the matching {@link CardOrganizer}.
 * Kept as a factory so that {@code Main} doesn't have to know every sorter
 * class — adding a new one only requires a new case here.
 */
public final class OrganizerFactory {

    public static final String RANDOM = "random";
    public static final String WORST_FIRST = "worst-first";
    public static final String RECENT_MISTAKES_FIRST = "recent-mistakes-first";

    private OrganizerFactory() {
    }

    public static List<String> supportedNames() {
        return Arrays.asList(RANDOM, WORST_FIRST, RECENT_MISTAKES_FIRST);
    }

    public static CardOrganizer create(String order) {
        if (order == null) {
            return new RandomSorter();
        }
        switch (order) {
            case RANDOM:
                return new RandomSorter();
            case WORST_FIRST:
                return new WorstFirstSorter();
            case RECENT_MISTAKES_FIRST:
                return new RecentMistakesFirstSorter();
            default:
                throw new IllegalArgumentException(
                    "Unknown order: " + order + ". Supported: " + supportedNames());
        }
    }
}
