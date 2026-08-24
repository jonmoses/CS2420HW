package assign05;

import java.util.List;
import timing.TimingExperiment;

/**
 *
 * @author Jonathan Moses
 * @version 06/10/2026
 */
public class MergeSortThresholdTimingExperiment extends TimingExperiment {

    private static final String PROBLEM_SIZE_DESCRIPTION = "threshold";
    private static final int THRESHOLD_MIN = 1;
    private static final int THRESHOLD_STEP = 1;
    private static final int THRESHOLD_COUNT = 1000; 
    private static final int EXPERIMENT_ITERATION_COUNT = 25;
    private static final int LIST_SIZE = 100_000;

    private List<Integer> list;
    private int currentThreshold;

    public static void main(String[] args) {
        TimingExperiment experiment = new MergeSortThresholdTimingExperiment();
        experiment.printResults();
    }

    public MergeSortThresholdTimingExperiment() {
        super(
            PROBLEM_SIZE_DESCRIPTION,
            THRESHOLD_MIN,
            THRESHOLD_COUNT,
            THRESHOLD_STEP,
            EXPERIMENT_ITERATION_COUNT
        );
    }

    @Override
    protected void setupExperiment(int problemSize) {
        currentThreshold = problemSize;
        list = ListSorter.generatePermuted(LIST_SIZE);
    }

    @Override
    protected void runComputation() {
        ListSorter.mergesort(list, currentThreshold);
    }
}
