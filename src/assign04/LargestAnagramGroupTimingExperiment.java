package assign04;

import java.util.Random;
import timing.TimingExperiment;

/**
 * Timing experiment for the getLargestAnagramGroup(String[]) method in AnagramChecker.
 *
 * Problem size N = the number of words in the input array.
 * Word length L is fixed at 8 characters throughout the experiment.
 * 
 * @author Jonathan Moses
 * @version 06/04/2026
 */
public class LargestAnagramGroupTimingExperiment extends TimingExperiment {

    private static final String PROBLEM_SIZE_DESCRIPTION = "arraySize";
    private static final int PROBLEM_SIZE_MIN = 100;
    private static final int PROBLEM_SIZE_STEP = 100;
    private static final int PROBLEM_SIZE_COUNT = 15;
    private static final int EXPERIMENT_ITERATION_COUNT = 10;
    private static final int WORD_LENGTH = 8;

    private String[] wordArray;
    private final Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment experiment = new LargestAnagramGroupTimingExperiment();
        experiment.printResults();
    }

    public LargestAnagramGroupTimingExperiment() {
        super(
            PROBLEM_SIZE_DESCRIPTION,
            PROBLEM_SIZE_MIN,
            PROBLEM_SIZE_COUNT,
            PROBLEM_SIZE_STEP,
            EXPERIMENT_ITERATION_COUNT
        );
    }

    /**
     * Builds an array of N random lowercase strings, each of length WORD_LENGTH.
     */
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
        AnagramChecker.getLargestAnagramGroup(wordArray);
    }
}
