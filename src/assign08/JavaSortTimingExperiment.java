package assign08;

import java.util.ArrayList;
import java.util.Collections;

import timing.ArrayListGenerator;
import timing.TimingExperiment;

/**
 * Experiment to measure the running times of sorting a permuted collection
 * of elements using Collections.sort, for various problem sizes.
 *
 * @author Jon Moses
 * @version July 2026
 */
public class JavaSortTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "element count";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 10;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 20;

    protected ArrayList<Integer> elements;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new JavaSortTimingExperiment();
        timingExperiment.printResults();
    }

    public JavaSortTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    /**
     * Generates an ArrayList with problemSize random integers in permuted order,
     * with each element unique.
     *
     * @param problemSize - the number of integers to fill the ArrayList
     */
    protected void setupExperiment(int problemSize) {
        elements = ArrayListGenerator.generatePermutedArrayListWithoutDuplicates(problemSize);
    }

    /**
     * Runs Collections.sort on the elements.
     */
    protected void runComputation() {
        Collections.sort(elements);
    }
}
