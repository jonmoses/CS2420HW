package assign05;

import java.util.List;

import timing.TimingExperiment;

public class QuickSortExperiment extends TimingExperiment {

	private static final String PROBLEM_SIZE_DESCRIPTION = "Pivot Strategy";

	private static final int EXPERIMENT_ITERATION_COUNT = 25;
	private static final int MIN_PROBLEM_SIZE = 10;
	private static final int PROBLEM_SIZE_COUNT = 100;
	private static final int PROBLEM_SIZE_INCREMENT = 200;

	private List<Integer> list;
	private PivotChooser<Integer> chooser;

	public static void main(String[] args) {
		TimingExperiment experiment = new QuickSortExperiment();
		experiment.printResults();
	}

	public QuickSortExperiment() {
		super("FirstPivotChooser - Iterations", MIN_PROBLEM_SIZE, PROBLEM_SIZE_COUNT, PROBLEM_SIZE_INCREMENT,
				EXPERIMENT_ITERATION_COUNT);
	}

	@Override
	protected void setupExperiment(int problemSize) {

		list = ListSorter.generatePermuted(problemSize);

		// chooser = new FirstPivotChooser<>();

		//chooser = new RandomPivotChooser<>();

		 chooser = new MedianOfThreePivotChooser<>();

	}

	@Override
	protected void runComputation() {
		ListSorter.quicksort(list, chooser);
	}
}