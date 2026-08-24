package assign09;

import java.util.Arrays;
import java.util.HashMap;

/**
 * Timing experiment that compares our HashTable to Java's HashMap on the same
 * workload: build a map of N entries, then look up every one of them.
 *
 * Keys are Strings, which have a good built-in hashCode, so the comparison is
 * between the two data structures and not affected by our hash functions.
 *
 * Problem size = number of entries stored.
 * Output is two columns (mine, java) so the results plot as two lines.
 *
 * @author Jon Moses
 * @version July 2026
 */
public class HashTableVsHashMapTimingExperiment {

	private static final int SIZE_MIN = 1000;
	private static final int SIZE_STEP = 1000;
	private static final int SIZE_COUNT = 20;
	private static final int ITERATION_COUNT = 10;

	// Kept live so the JIT cannot delete the timed lookups.
	private static long sink = 0;

	public static void main(String[] args) {
		medianLookupTime(buildMine(SIZE_MIN)); // warm up

		System.out.println("N\tmine\tjava");
		for (int i = 0; i < SIZE_COUNT; i++) {
			int size = SIZE_MIN + i * SIZE_STEP;

			long mine = medianLookupTime(buildMine(size));
			long java = medianLookupTime(buildJava(size));

			System.out.println(size + "\t" + mine + "\t" + java);
		}
		if (sink == Long.MIN_VALUE)
			System.out.println(sink);
	}

	/**
	 * Times one full pass of get() over every key, taking the median over several
	 * iterations.
	 *
	 * @param job - a map already filled, plus the keys to look up
	 * @return the median elapsed time in nanoseconds
	 */
	private static long medianLookupTime(Lookup job) {
		long[] times = new long[ITERATION_COUNT];
		for (int i = 0; i < ITERATION_COUNT; i++) {
			long start = System.nanoTime();
			job.run();
			times[i] = System.nanoTime() - start;
		}
		Arrays.sort(times);
		return times[ITERATION_COUNT / 2];
	}

	/**
	 * Builds our HashTable with size String-keyed entries.
	 *
	 * @param size - the number of entries to store
	 * @return a job that looks up all of those keys
	 */
	private static Lookup buildMine(int size) {
		HashTable<String, Integer> table = new HashTable<String, Integer>();
		String[] keys = new String[size];
		for (int i = 0; i < size; i++) {
			keys[i] = "key #" + i;
			table.put(keys[i], i);
		}
		return () -> {
			for (String k : keys)
				sink += table.get(k);
		};
	}

	/**
	 * Builds a Java HashMap with size String-keyed entries.
	 *
	 * @param size - the number of entries to store
	 * @return a job that looks up all of those keys
	 */
	private static Lookup buildJava(int size) {
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		String[] keys = new String[size];
		for (int i = 0; i < size; i++) {
			keys[i] = "key #" + i;
			map.put(keys[i], i);
		}
		return () -> {
			for (String k : keys)
				sink += map.get(k);
		};
	}

	/**
	 * A prepared lookup pass to time.
	 */
	private interface Lookup {
		void run();
	}
}
