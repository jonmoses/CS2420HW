package assign05;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Jonathan Mosesd
 * @version 06/10/2026
 */
public class SortComparisonTimingExperiment {

    private static final int MERGE_THRESHOLD = 35;
    private static final int LIST_SIZE_MIN = 8_000;
    private static final int LIST_SIZE_STEP = 8_000;
    private static final int SIZE_COUNT = 20;      
    private static final int ITERATION_COUNT = 10;

    private static final PivotChooser<Integer> MEDIAN_OF_THREE = new MedianOfThreePivotChooser<>();
    private static final Random RNG = new Random();

    public static void main(String[] args) {
        System.out.println("N\t"
            + "merge_permuted\t"
            + "merge_descending\t"
            + "merge_nearly_asc\t"
            + "quick_permuted\t"
            + "quick_descending\t"
            + "quick_nearly_asc");

        for (int i = 0; i < SIZE_COUNT; i++) {
            final int size = LIST_SIZE_MIN + i * LIST_SIZE_STEP;

            long mergePermuted    = medianTime(() -> ListSorter.mergesort(ListSorter.generatePermuted(size), MERGE_THRESHOLD));
            long mergeDescending  = medianTime(() -> ListSorter.mergesort(ListSorter.generateDescending(size), MERGE_THRESHOLD));
            long mergeNearlyAsc   = medianTime(() -> ListSorter.mergesort(generateNearlyAscending(size), MERGE_THRESHOLD));
            long quickPermuted    = medianTime(() -> ListSorter.quicksort(ListSorter.generatePermuted(size), MEDIAN_OF_THREE));
            long quickDescending  = medianTime(() -> ListSorter.quicksort(ListSorter.generateDescending(size), MEDIAN_OF_THREE));
            long quickNearlyAsc   = medianTime(() -> ListSorter.quicksort(generateNearlyAscending(size), MEDIAN_OF_THREE));

            System.out.println(size + "\t"
                + mergePermuted + "\t"
                + mergeDescending + "\t"
                + mergeNearlyAsc + "\t"
                + quickPermuted + "\t"
                + quickDescending + "\t"
                + quickNearlyAsc);
        }
    }

    /**
     * helper method to generate list with a couple elemments swapped
     */
    private static List<Integer> generateNearlyAscending(int size) {
        List<Integer> list = ListSorter.generateAscending(size);
        int swaps = Math.max(1, size / 100);
        for (int i = 0; i < swaps; i++) {
            int a = RNG.nextInt(size);
            int b = RNG.nextInt(size);
            Collections.swap(list, a, b);
        }
        return list;
    }

    private static long medianTime(Runnable computation) {
        long[] times = new long[ITERATION_COUNT];
        for (int i = 0; i < ITERATION_COUNT; i++) {
            long start = System.nanoTime();
            computation.run();
            times[i] = System.nanoTime() - start;
        }
        Arrays.sort(times);
        return times[ITERATION_COUNT / 2];
    }
}
