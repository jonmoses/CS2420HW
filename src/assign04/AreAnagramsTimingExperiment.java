package assign04;

import java.util.Random;
import timing.TimingExperiment;

/**
 * Timing experiment for the areAnagrams method in AnagramChecker.
 *
 * Problem size N = the length of each input string.
 *
 * @author Jonathan Moses
 * @version 06/04/2026
 */
public class AreAnagramsTimingExperiment extends TimingExperiment {

    private static final String PROBLEM_SIZE_DESCRIPTION = "stringLength";
    private static final int PROBLEM_SIZE_MIN = 200;
    private static final int PROBLEM_SIZE_STEP = 200;
    private static final int PROBLEM_SIZE_COUNT = 20;
    private static final int EXPERIMENT_ITERATION_COUNT = 50;

    private String word1;
    private String word2;

    private final Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment experiment = new AreAnagramsTimingExperiment();
        experiment.printResults();
    }

    public AreAnagramsTimingExperiment() {
        super(
            PROBLEM_SIZE_DESCRIPTION,
            PROBLEM_SIZE_MIN,
            PROBLEM_SIZE_COUNT,
            PROBLEM_SIZE_STEP,
            EXPERIMENT_ITERATION_COUNT
        );
    }

    /**
     * Builds two anagram strings of the given length.
     * word1 is a random lowercase string; word2 is word1 shuffled.
     */
    @Override
    protected void setupExperiment(int problemSize) {
        char[] chars = new char[problemSize];
        // randomly create the first word
        for (int i = 0; i < problemSize; i++) {
            chars[i] = (char) ('a' + rng.nextInt(26));
        }
        word1 = new String(chars);
        // randomly shuffle the letters of word 1 to create teh second word
        for (int i = problemSize - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            char tmp = chars[i];
            chars[i] = chars[j];
            chars[j] = tmp;
        }
        word2 = new String(chars);
    }

    @Override
    protected void runComputation() {
        AnagramChecker.areAnagrams(word1, word2);
    }
}
