package assign09;

import java.util.Arrays;

/**
 * Timing experiment that compares the three primary hash functions
 * (StudentBadHash, StudentMediumHash, StudentGoodHash) by measuring how long it
 * takes to look up every key in a HashTable built with that hash.
 *
 * A poor hash clusters keys onto the same probe sequences, so lookups have to
 * probe farther and take longer as the table grows. A good hash keeps lookups
 * near O(1).
 *
 * Problem size = number of students stored in the table.
 * Output is three columns (bad, medium, good) so the results plot as three lines.
 *
 * @author Jon Moses
 * @version July 2026
 */
public class StudentHashTimingExperiment {

	private static final int SIZE_MIN = 1000;
	private static final int SIZE_STEP = 1000;
	private static final int SIZE_COUNT = 20;
	private static final int ITERATION_COUNT = 10;

	// Kept live so the JIT cannot delete the timed lookups.
	private static long sink = 0;

	public static void main(String[] args) {
		if (args.length > 0 && args[0].equals("collisions"))
			printCollisions();
		else
			printTiming();
	}

	/**
	 * Prints median lookup time for each hash as the table grows.
	 */
	private static void printTiming() {
		medianLookupTime(buildBad(SIZE_MIN)); // warm up

		System.out.println("N\tbad\tmedium\tgood");
		for (int i = 0; i < SIZE_COUNT; i++) {
			int size = SIZE_MIN + i * SIZE_STEP;

			long bad = medianLookupTime(buildBad(size));
			long medium = medianLookupTime(buildMedium(size));
			long good = medianLookupTime(buildGood(size));

			System.out.println(size + "\t" + bad + "\t" + medium + "\t" + good);
		}
		if (sink == Long.MIN_VALUE)
			System.out.println(sink);
	}

	/**
	 * Prints the total collisions each hash causes while building a table of N
	 * students.
	 */
	private static void printCollisions() {
		System.out.println("N\tbad\tmedium\tgood");
		for (int i = 0; i < SIZE_COUNT; i++) {
			int size = SIZE_MIN + i * SIZE_STEP;
			System.out.println(size + "\t" + collisionsBad(size) + "\t" + collisionsMedium(size) + "\t"
					+ collisionsGood(size));
		}
	}

	/**
	 * Times one full pass of get() over every key, taking the median over several
	 * iterations.
	 *
	 * @param job - a table already filled, plus the keys to look up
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
	 * Builds a table of size students keyed by StudentBadHash.
	 *
	 * @param size - the number of students to store
	 * @return a job that looks up all of those students
	 */
	private static Lookup buildBad(int size) {
		HashTable<StudentBadHash, Integer> table = new HashTable<StudentBadHash, Integer>();
		StudentBadHash[] keys = new StudentBadHash[size];
		for (int i = 0; i < size; i++) {
			keys[i] = new StudentBadHash(2 * i + 1, "first name #" + i, "last name #" + i);
			table.put(keys[i], i);
		}
		return () -> {
			for (StudentBadHash k : keys)
				sink += table.get(k);
		};
	}

	/**
	 * Builds a table of size students keyed by StudentMediumHash.
	 *
	 * @param size - the number of students to store
	 * @return a job that looks up all of those students
	 */
	private static Lookup buildMedium(int size) {
		HashTable<StudentMediumHash, Integer> table = new HashTable<StudentMediumHash, Integer>();
		StudentMediumHash[] keys = new StudentMediumHash[size];
		for (int i = 0; i < size; i++) {
			keys[i] = new StudentMediumHash(2 * i + 1, "first name #" + i, "last name #" + i);
			table.put(keys[i], i);
		}
		return () -> {
			for (StudentMediumHash k : keys)
				sink += table.get(k);
		};
	}

	/**
	 * Builds a table of size students keyed by StudentGoodHash.
	 *
	 * @param size - the number of students to store
	 * @return a job that looks up all of those students
	 */
	private static Lookup buildGood(int size) {
		HashTable<StudentGoodHash, Integer> table = new HashTable<StudentGoodHash, Integer>();
		StudentGoodHash[] keys = new StudentGoodHash[size];
		for (int i = 0; i < size; i++) {
			keys[i] = new StudentGoodHash(2 * i + 1, "first name #" + i, "last name #" + i);
			table.put(keys[i], i);
		}
		return () -> {
			for (StudentGoodHash k : keys)
				sink += table.get(k);
		};
	}

	/**
	 * Counts collisions from building a StudentBadHash table of size students.
	 *
	 * @param size - the number of students to store
	 * @return the table's total collision count
	 */
	private static int collisionsBad(int size) {
		HashTable<StudentBadHash, Integer> table = new HashTable<StudentBadHash, Integer>();
		for (int i = 0; i < size; i++)
			table.put(new StudentBadHash(2 * i + 1, "first name #" + i, "last name #" + i), i);
		return table.getCollisions();
	}

	/**
	 * Counts collisions from building a StudentMediumHash table of size students.
	 *
	 * @param size - the number of students to store
	 * @return the table's total collision count
	 */
	private static int collisionsMedium(int size) {
		HashTable<StudentMediumHash, Integer> table = new HashTable<StudentMediumHash, Integer>();
		for (int i = 0; i < size; i++)
			table.put(new StudentMediumHash(2 * i + 1, "first name #" + i, "last name #" + i), i);
		return table.getCollisions();
	}

	/**
	 * Counts collisions from building a StudentGoodHash table of size students.
	 *
	 * @param size - the number of students to store
	 * @return the table's total collision count
	 */
	private static int collisionsGood(int size) {
		HashTable<StudentGoodHash, Integer> table = new HashTable<StudentGoodHash, Integer>();
		for (int i = 0; i < size; i++)
			table.put(new StudentGoodHash(2 * i + 1, "first name #" + i, "last name #" + i), i);
		return table.getCollisions();
	}

	/**
	 * A prepared lookup pass to time.
	 */
	private interface Lookup {
		void run();
	}
}
