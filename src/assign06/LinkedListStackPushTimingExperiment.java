package assign06;

import java.util.Random;

import timing.TimingExperiment;

/**
 * Experiment to measure the running times of pushing elements onto a
 * LinkedListStack, for various problem sizes.
 *
 * @author jonmoses
 * @version 06/18/2026
 */
public class LinkedListStackPushTimingExperiment extends TimingExperiment {
    private static String problemSizeDescription = "problem size (number of pushes)";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 50;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 50;

    private final Random rng = new Random();

    private LinkedListStack<Integer> stack;
    private int[] valuesToPush;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new LinkedListStackPushTimingExperiment();
        timingExperiment.printResults();
    }

    public LinkedListStackPushTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        stack = new LinkedListStack<Integer>();
        valuesToPush = new int[problemSize];
        for (int i = 0; i < problemSize; i++)
            valuesToPush[i] = rng.nextInt();
    }


    @Override
    protected void runComputation() {
        for (int i = 0; i < valuesToPush.length; i++)
            stack.push(valuesToPush[i]);
    }
}
