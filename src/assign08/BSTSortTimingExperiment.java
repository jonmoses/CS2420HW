package assign08;

import java.util.ArrayList;

import timing.ArrayListGenerator;
import timing.TimingExperiment;

/**
 * Experiment to measure the running times of sorting a permuted collection
 * of elements using SortViaBST.sort, for various problem sizes.
 *
 * @author Jon Moses
 * @version July 2026
 */
public class BSTSortTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "element count";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 10;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 20;

    protected ArrayList<Integer> elements;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new BSTSortTimingExperiment();
        timingExperiment.printResults();
    }

    public BSTSortTimingExperiment() {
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
     * Runs SortViaBST's sort method on the elements.
     */
    protected void runComputation() {
        SortViaBST.sort(elements);
    }
}
