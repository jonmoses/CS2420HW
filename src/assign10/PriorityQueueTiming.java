package assign10;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * Timing experiment for the basic BinaryMaxHeap (PriorityQueue) operations:
 * add, peek, and extract.
 *
 * EXPERIMENT DESIGN
 * -----------------
 * Goal: empirically confirm the documented running times of the priority
 * queue operations as the number of items N in the heap grows:
 *     add     -> O(1) average, O(log N) worst case
 *     peek    -> O(1)
 *     extract -> O(log N)
 *
 * For each problem size N (PROBLEM_SIZES below) we measure the *average time
 * of a single operation* as follows:
 *
 *   peek:    Build a heap holding N random integers (NOT timed). Then call
 *            peek() PEEK_REPS times in a tight loop and divide the total
 *            elapsed time by PEEK_REPS. peek() does not mutate the heap, so
 *            the heap stays at size N for every one of the timed calls. A
 *            running "sink" accumulates the returned values and is printed at
 *            the end so the JIT cannot delete the loop as dead code.
 *
 *   add:     Starting from an empty heap, add all N random integers while the
 *            clock runs, then divide the total elapsed time by N. This is the
 *            average cost of one add taken over a heap that grows from size 0
 *            to size N (this is exactly the amortized/average-case scenario
 *            the O(1) claim describes, including the array-doubling regrowth).
 *
 *   extract: Build a heap holding N random integers (NOT timed). Then extract
 *            all N items while the clock runs, and divide the total elapsed
 *            time by N. This is the average cost of one extract taken over a
 *            heap that shrinks from size N to 0. The average of log(k) for
 *            k = N..1 is still Theta(log N), so the O(log N) shape is
 *            preserved.
 *
 * CONTROLLING FOR NOISE
 * ---------------------
 *   - JVM warm-up: WARMUP_TRIALS full passes over every size are run and
 *     discarded before any timing is recorded, so the HotSpot JIT has
 *     compiled the hot methods to native code before measurement.
 *   - Repeated trials: each measurement is repeated TIMED_TRIALS times and the
 *     MINIMUM per-operation time is kept. The minimum is the least
 *     contaminated by OS scheduling / GC pauses (those can only add time).
 *   - Fresh random data per trial, generated from a fixed seed so the run is
 *     reproducible.
 *   - System.gc() is requested between trials to reduce the chance of a GC
 *     pause landing inside a timed region.
 *
 * OUTPUT
 * ------
 * Three tab-separated data files ("N <tab> nanoseconds-per-operation"), written
 * to the CS2420Analysis/Assignment10 directory, one per operation:
 *     AddTimingData, PeekTimingData, ExtractTimingData
 * The Python script plots.py reads these and produces the figures.
 *
 * HOW TO REPRODUCE
 * ----------------
 *   1. Compile the assign10 package.
 *   2. Run this class's main method (no arguments).
 *   3. Run CS2420Analysis/Assignment10/plots.py to regenerate the plots.
 *
 * @author Jonathan Moses
 * @version July 16, 2026
 */
public class PriorityQueueTiming {

	/** Heap sizes (N) at which each operation is measured. */
	private static final int[] PROBLEM_SIZES = {
			1_000_000, 2_000_000, 3_000_000, 4_000_000, 5_000_000,
			6_000_000, 7_000_000, 8_000_000, 9_000_000, 10_000_000
	};

	/** Number of peek() calls timed per measurement (peek is very fast). */
	private static final int PEEK_REPS = 20_000_000;

	/** Full warm-up passes discarded before timing begins. */
	private static final int WARMUP_TRIALS = 2;

	/** Timed trials per data point; the minimum is kept. */
	private static final int TIMED_TRIALS = 5;

	/** Fixed seed -> reproducible input data. */
	private static final long SEED = 42;

	/** Directory where the timing data files are written. */
	private static final String OUT_DIR =
			System.getProperty("user.home") + "/PycharmProjects/CS2420Analysis/Assignment10";

	// Sink to defeat dead-code elimination of the peek loop.
	private static long sink = 0;

	public static void main(String[] args) throws IOException {
		double[] addTimes = new double[PROBLEM_SIZES.length];
		double[] peekTimes = new double[PROBLEM_SIZES.length];
		double[] extractTimes = new double[PROBLEM_SIZES.length];

		// ---- Warm up the JIT (results discarded) ----
		System.out.println("Warming up the JVM (" + WARMUP_TRIALS + " passes)...");
		for (int w = 0; w < WARMUP_TRIALS; w++) {
			for (int size : new int[] {500_000, 1_000_000}) {
				ArrayList<Integer> data = randomData(size, SEED + w);
				timeAdd(data);
				BinaryMaxHeap<Integer> heap = new BinaryMaxHeap<>(data);
				timePeek(heap);
				timeExtract(data);
			}
		}

		// ---- Timed measurement ----
		System.out.printf("%12s%18s%18s%18s%n",
				"N", "add (ns/op)", "peek (ns/op)", "extract (ns/op)");
		for (int i = 0; i < PROBLEM_SIZES.length; i++) {
			int n = PROBLEM_SIZES[i];

			double bestAdd = Double.MAX_VALUE;
			double bestPeek = Double.MAX_VALUE;
			double bestExtract = Double.MAX_VALUE;

			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				// Fresh, reproducible data for this (size, trial).
				ArrayList<Integer> data = randomData(n, SEED + trial);
				System.gc();

				// add: build empty -> N, average per add.
				bestAdd = Math.min(bestAdd, timeAdd(data));

				// peek: on a full heap of size N, average per peek.
				BinaryMaxHeap<Integer> heap = new BinaryMaxHeap<>(data);
				bestPeek = Math.min(bestPeek, timePeek(heap));

				// extract: full heap of size N -> empty, average per extract.
				bestExtract = Math.min(bestExtract, timeExtract(data));
			}

			addTimes[i] = bestAdd;
			peekTimes[i] = bestPeek;
			extractTimes[i] = bestExtract;
			System.out.printf("%12d%18.4f%18.6f%18.4f%n",
					n, bestAdd, bestPeek, bestExtract);
		}

		writeData("AddTimingData", addTimes);
		writeData("PeekTimingData", peekTimes);
		writeData("ExtractTimingData", extractTimes);

		System.out.println("\nData files written to " + OUT_DIR);
		// Print the sink so the JVM must actually execute the peek loop.
		System.out.println("(sink = " + sink + ")");
	}

	/**
	 * Times adding every item of {@code data} to a fresh empty heap.
	 * @return average nanoseconds per add.
	 */
	private static double timeAdd(ArrayList<Integer> data) {
		BinaryMaxHeap<Integer> heap = new BinaryMaxHeap<>();
		long start = System.nanoTime();
		for (Integer item : data) {
			heap.add(item);
		}
		long elapsed = System.nanoTime() - start;
		return (double) elapsed / data.size();
	}

	/**
	 * Times PEEK_REPS calls to peek() on a full heap (heap unchanged).
	 * @return average nanoseconds per peek.
	 */
	private static double timePeek(BinaryMaxHeap<Integer> heap) {
		long local = 0;
		long start = System.nanoTime();
		for (int i = 0; i < PEEK_REPS; i++) {
			local += heap.peek();
		}
		long elapsed = System.nanoTime() - start;
		sink += local;
		return (double) elapsed / PEEK_REPS;
	}

	/**
	 * Times extracting all items from a heap built from {@code data}.
	 * The heap build is NOT included in the timed region.
	 * @return average nanoseconds per extract.
	 */
	private static double timeExtract(ArrayList<Integer> data) {
		BinaryMaxHeap<Integer> heap = new BinaryMaxHeap<>(data);
		int n = heap.size();
		long start = System.nanoTime();
		while (!heap.isEmpty()) {
			sink += heap.extract();
		}
		long elapsed = System.nanoTime() - start;
		return (double) elapsed / n;
	}

	/** Generates {@code n} random integers with the given seed. */
	private static ArrayList<Integer> randomData(int n, long seed) {
		Random rng = new Random(seed);
		ArrayList<Integer> data = new ArrayList<>(n);
		for (int i = 0; i < n; i++) {
			data.add(rng.nextInt());
		}
		Collections.shuffle(data, rng);
		return data;
	}

	/** Writes "N <tab> ns-per-op" rows for each problem size. */
	private static void writeData(String filename, double[] times) throws IOException {
		try (PrintWriter out = new PrintWriter(new FileWriter(OUT_DIR + "/" + filename))) {
			for (int i = 0; i < PROBLEM_SIZES.length; i++) {
				out.printf("%d\t%.6f%n", PROBLEM_SIZES[i], times[i]);
			}
		}
	}
}
