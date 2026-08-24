package assign03;

import java.util.Random;
import timing.TimingExperiment;

/**
 * Timing experiment for adding a value to a set.
 *
 * @author CS 2420 Course Staff
 * @version 2025-05-22
 */
public class ArraySetAddTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "setSize";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 150;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 20;

    private ArraySet<Integer> set = new ArraySet<Integer>();
    private int maxElement;

    private Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new ArraySetAddTimingExperiment();
        timingExperiment.printResults();
    }

    public ArraySetAddTimingExperiment() {
        super(
            problemSizeDescription,
            problemSizeMin,
            problemSizeCount,
            problemSizeStep,
            experimentIterationCount
        );
    }

    /**
     * Populate the set with the given number of elements and define the next element to add.
     * @param problemSize - the size of the set
     *
     * @implNote We construct the set only one time in the constructor above. In order
     * to set up each experiment, we will clear the set and populate it with new elements.
     * This will likely be more memory-efficient than constructing a new set each time.
     * However, if you prefer, you may define set to be a new ArraySet each time.
     *
     * @implNote By populating the set with random elements, the compiler won't be able
     * to optimize this code which will make the timing experiment more reliable. Each new
     * element will be larger than the previous element by a random amount between 5 and 10.
     *
     * @implNote Since the setup is not being timed, the elements may be inserted in order
     * from smallest to largest in order to speed up the insertion process.
     */
    @Override
    protected void setupExperiment(int problemSize) {
        this.set.clear();
        int element = 100;
        for (int i = 0; i < problemSize; i++) {
            element += rng.nextInt(5, 11);
            this.set.add(element);
        }
        this.maxElement = element;
    }

    /**
     * Run the add method for the set and value constructed during setup.
     */
    @Override
    protected void runComputation() {
        this.set.add(rng.nextInt(100, this.maxElement));
    }
}
