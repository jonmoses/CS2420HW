package assign04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import timing.TimingExperiment;

/**
 * Timing experiment for getLargestAnagramGroup using Java's Arrays.sort instead
 * of the custom insertion sort. Uses identical parameters to
 * LargestAnagramGroupTimingExperiment so the results can be compared directly.
 *
 * Problem size N = the number of words in the input array.
 * Word length L is fixed at 8 characters throughout the experiment.
 *
 * Setup choices: identical to LargestAnagramGroupTimingExperiment —
 * same N range, same step, same iteration count, same word length — so that
 * the only variable between the two experiments is the sorting algorithm.
 *
 * @author Jonathan Moses
 * @version 06/04/2026
 */
public class LargestAnagramGroupJavaSortTimingExperiment extends TimingExperiment {

    private static final String PROBLEM_SIZE_DESCRIPTION = "arraySize";
    private static final int PROBLEM_SIZE_MIN = 100;
    private static final int PROBLEM_SIZE_STEP = 100;
    private static final int PROBLEM_SIZE_COUNT = 15;
    private static final int EXPERIMENT_ITERATION_COUNT = 10;
    private static final int WORD_LENGTH = 8;

    private String[] wordArray;
    private final Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment experiment = new LargestAnagramGroupJavaSortTimingExperiment();
        experiment.printResults();
    }

    public LargestAnagramGroupJavaSortTimingExperiment() {
        super(
            PROBLEM_SIZE_DESCRIPTION,
            PROBLEM_SIZE_MIN,
            PROBLEM_SIZE_COUNT,
            PROBLEM_SIZE_STEP,
            EXPERIMENT_ITERATION_COUNT
        );
    }

    /**
     * Sorts a string's characters using Arrays.sort on a primitive char array.
     * This is O(L log L) vs the O(L²) insertion sort used in AnagramChecker.sort.
     */
    private static String sortJava(String word) {
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    private static boolean areAnagramsJava(String word1, String word2) {
        return sortJava(word1.toLowerCase()).equals(sortJava(word2.toLowerCase()));
    }

    private static String[] getLargestAnagramGroupJava(String[] wordArray) {
        int bestCount = 0;
        String[] best = {};
        for (String word : wordArray) {
            int count = 0;
            ArrayList<String> group = new ArrayList<>();
            for (int i = 0; i < wordArray.length; i++) {
                if (areAnagramsJava(word, wordArray[i])) {
                    count++;
                    group.add(wordArray[i]);
                }
            }
            if (count > bestCount) {
                bestCount = count;
                best = group.toArray(new String[0]);
            }
        }
        return bestCount == 1 ? new String[0] : best;
    }

    @Override
    protected void setupExperiment(int problemSize) {
        wordArray = new String[problemSize];
        for (int i = 0; i < problemSize; i++) {
            char[] chars = new char[WORD_LENGTH];
            for (int j = 0; j < WORD_LENGTH; j++) {
                chars[j] = (char) ('a' + rng.nextInt(26));
            }
            wordArray[i] = new String(chars);
        }
    }

    @Override
    protected void runComputation() {
        getLargestAnagramGroupJava(wordArray);
    }
}
