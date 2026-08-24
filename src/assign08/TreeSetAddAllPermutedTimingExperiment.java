package assign08;

import java.util.ArrayList;
import java.util.TreeSet;

import timing.ArrayListGenerator;
import timing.TimingExperiment;

/**
 * Experiment to measure the running times of adding a permuted ordered collection
 * of elements to a java.util.TreeSet via addAll, for various problem sizes.
 *
 * @author Jon Moses
 * @version July 2026
 */
public class TreeSetAddAllPermutedTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "element count";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 10;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 100;

    protected TreeSet<Integer> sortedSet;
    protected ArrayList<Integer> elements;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new TreeSetAddAllPermutedTimingExperiment();
        timingExperiment.printResults();
    }

    public TreeSetAddAllPermutedTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    /**
     * Creates an empty TreeSet and generates an ArrayList with problemSize random integers in
     * permuted order, with each element unique.
     *
     * @param problemSize - the number of integers to fill the ArrayList
     */
    protected void setupExperiment(int problemSize) {
        sortedSet = new TreeSet<Integer>();
        elements = ArrayListGenerator.generatePermutedArrayListWithoutDuplicates(problemSize);
    }

    /**
     * Runs the addAll method for the TreeSet.
     */
    protected void runComputation() {
        sortedSet.addAll(elements);
    }
}
