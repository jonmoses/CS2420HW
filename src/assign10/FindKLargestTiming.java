package assign10;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Timing experiment comparing the two solutions to the find-k-largest problem:
 *
 *     findKLargestHeap  -- build a BinaryMaxHeap of all N items (O(N)), then
 *                          extract the top k (k * O(log N)).  Total O(N + k log N).
 *     findKLargestSort  -- copy the list and call Java's sort (O(N log N)),
 *                          then take the first k.  Total O(N log N), independent of k.
 *
 * EXPERIMENT DESIGN
 * -----------------
 * The interesting variable is k, so we hold the input size N FIXED and sweep k
 * across many orders of magnitude, from k = 1 up to k = N. At each k we measure
 * the wall-clock time of a single whole call to each method.
 *
 * Prediction:
 *     - findKLargestSort should be ~flat in k (it always sorts all N items;
 *       k only picks how many of the sorted items to return).
 *     - findKLargestHeap should be ~flat and cheap while k is small (the O(N)
 *       heap-build dominates), then rise once k*log N becomes comparable to N,
 *       approaching the sort's cost as k -> N (that regime is essentially
 *       heapsort, also O(N log N)).
 *     - There should be a crossover: for small k the heap wins; for k near N
 *       the two are comparable.
 *
 * The input list is the SAME N random Integers for every measurement (both
 * methods copy their input internally -- the heap constructor copies into its
 * backing array, and findKLargestSort copies into a new ArrayList -- so the
 * shared input is never mutated and reusing it is safe and fair).
 *
 * CONTROLLING FOR NOISE  (same protocol as PriorityQueueTiming)
 * -------------------------------------------------------------
 *   - JVM warm-up: WARMUP_TRIALS full passes over the k-sweep are run and
 *     discarded so HotSpot JIT-compiles the hot code before measurement.
 *   - Each data point is the MINIMUM over TIMED_TRIALS timed calls (the minimum
 *     is least polluted by GC / OS scheduling, which can only add time).
 *   - Fixed RNG seed -> reproducible input.
 *   - System.gc() is requested before each timed call.
 *   - A sink consumes each result so the JIT cannot elide the call.
 *
 * OUTPUT
 * ------
 * Two tab-separated data files ("k <tab> milliseconds"), written to
 * CS2420Analysis/Assignment10:
 *     HeapKLargestData, SortKLargestData
 * plots.py reads these and produces the comparison figures.
 *
 * HOW TO REPRODUCE
 * ----------------
 *   1. Compile the assign10 package.
 *   2. Run this class's main method (recommend: java -Xmx4g).
 *   3. Run CS2420Analysis/Assignment10/plots.py.
 *
 * @author Jonathan Moses
 * @version July 16, 2026
 */
public class FindKLargestTiming {

	/** Fixed input size for the whole k-sweep. */
	private static final int N = 2_000_000;

	/** k values swept (geometric-ish spacing up to N). */
	private static final int[] K_VALUES = {
			1, 10, 100, 1_000, 10_000, 50_000, 100_000,
			250_000, 500_000, 1_000_000, 1_500_000, 2_000_000
	};

	/** Full warm-up passes discarded before timing begins. */
	private static final int WARMUP_TRIALS = 2;

	/** Timed trials per data point; the minimum is kept. */
	private static final int TIMED_TRIALS = 5;

	/** Fixed seed -> reproducible input data. */
	private static final long SEED = 42;

	/** Directory where the timing data files are written. */
	private static final String OUT_DIR =
			System.getProperty("user.home") + "/PycharmProjects/CS2420Analysis/Assignment10";

	// Sink to defeat dead-code elimination.
	private static long sink = 0;

	public static void main(String[] args) throws IOException {
		// One shared, reproducible input list of N random integers.
		List<Integer> items = randomData(N, SEED);

		double[] heapMs = new double[K_VALUES.length];
		double[] sortMs = new double[K_VALUES.length];

		// ---- Warm up the JIT (results discarded) ----
		System.out.println("Warming up the JVM (" + WARMUP_TRIALS + " passes)...");
		for (int w = 0; w < WARMUP_TRIALS; w++) {
			for (int k : K_VALUES) {
				timeHeap(items, k);
				timeSort(items, k);
			}
		}

		// ---- Timed measurement ----
		System.out.printf("N = %d%n", N);
		System.out.printf("%12s%18s%18s%n", "k", "heap (ms)", "sort (ms)");
		for (int i = 0; i < K_VALUES.length; i++) {
			int k = K_VALUES[i];

			double bestHeap = Double.MAX_VALUE;
			double bestSort = Double.MAX_VALUE;
			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				System.gc();
				bestHeap = Math.min(bestHeap, timeHeap(items, k));
				System.gc();
				bestSort = Math.min(bestSort, timeSort(items, k));
			}

			heapMs[i] = bestHeap;
			sortMs[i] = bestSort;
			System.out.printf("%12d%18.4f%18.4f%n", k, bestHeap, bestSort);
		}

		writeData("HeapKLargestData", heapMs);
		writeData("SortKLargestData", sortMs);

		System.out.println("\nData files written to " + OUT_DIR);
		System.out.println("(sink = " + sink + ")");
	}

	/** Times one whole findKLargestHeap call. @return milliseconds. */
	private static double timeHeap(List<Integer> items, int k) {
		long start = System.nanoTime();
		List<Integer> result = FindKLargest.findKLargestHeap(items, k);
		long elapsed = System.nanoTime() - start;
		sink += result.size();
		return elapsed / 1_000_000.0;
	}

	/** Times one whole findKLargestSort call. @return milliseconds. */
	private static double timeSort(List<Integer> items, int k) {
		long start = System.nanoTime();
		List<Integer> result = FindKLargest.findKLargestSort(items, k);
		long elapsed = System.nanoTime() - start;
		sink += result.size();
		return elapsed / 1_000_000.0;
	}

	/** Generates {@code n} random integers with the given seed. */
	private static List<Integer> randomData(int n, long seed) {
		Random rng = new Random(seed);
		ArrayList<Integer> data = new ArrayList<>(n);
		for (int i = 0; i < n; i++) {
			data.add(rng.nextInt());
		}
		Collections.shuffle(data, rng);
		return data;
	}

	/** Writes "k <tab> milliseconds" rows. */
	private static void writeData(String filename, double[] times) throws IOException {
		try (PrintWriter out = new PrintWriter(new FileWriter(OUT_DIR + "/" + filename))) {
			for (int i = 0; i < K_VALUES.length; i++) {
				out.printf("%d\t%.6f%n", K_VALUES[i], times[i]);
			}
		}
	}
}
