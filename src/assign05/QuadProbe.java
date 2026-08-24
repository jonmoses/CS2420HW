package assign05;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Throwaway diagnostic: replicates ListSorter.quicksortHelper's partition
 * EXACTLY, but counts comparisons and tracks max recursion depth, so we can
 * see whether median-of-three quicksort actually degrades on descending data.
 */
public class QuadProbe {

    static long comparisons;
    static int maxDepth;

    public static void main(String[] args) {
        int[] sizes = {2000, 4000, 8000, 16000, 32000};
        PivotChooser<Integer> med = new MedianOfThreePivotChooser<>();

        System.out.println("N\tperm_cmp\tperm_depth\tdesc_cmp\tdesc_depth\tdesc_cmp/N^2");
        for (int n : sizes) {
            comparisons = 0; maxDepth = 0;
            sortCounting(permuted(n), med);
            long permCmp = comparisons; int permDepth = maxDepth;

            comparisons = 0; maxDepth = 0;
            sortCounting(descending(n), med);
            long descCmp = comparisons; int descDepth = maxDepth;

            System.out.printf("%d\t%d\t%d\t%d\t%d\t%.4f%n",
                n, permCmp, permDepth, descCmp, descDepth,
                (double) descCmp / ((double) n * n));
        }
    }

    static List<Integer> ascending(int n) {
        List<Integer> l = new ArrayList<>(n);
        for (int v = 1; v <= n; v++) l.add(v);
        return l;
    }
    static List<Integer> descending(int n) {
        List<Integer> l = new ArrayList<>(n);
        for (int v = n; v >= 1; v--) l.add(v);
        return l;
    }
    static List<Integer> permuted(int n) {
        List<Integer> l = ascending(n);
        Collections.shuffle(l);
        return l;
    }

    static <T extends Comparable<? super T>> void sortCounting(List<T> list, PivotChooser<T> chooser) {
        if (list.size() <= 1) return;
        helper(list, 0, list.size() - 1, chooser, 1);
    }

    // EXACT copy of ListSorter.quicksortHelper, with counters added.
    static <T extends Comparable<? super T>> void helper(List<T> list, int startIndex, int endIndex,
            PivotChooser<T> chooser, int depth) {
        if (depth > maxDepth) maxDepth = depth;
        if (list.size() <= 1 || startIndex >= endIndex) return;

        int pivotIndex = chooser.getPivotIndex(list, startIndex, endIndex);

        T temp = list.get(endIndex);
        list.set(endIndex, list.get(pivotIndex));
        list.set(pivotIndex, temp);

        T pivotValue = list.get(endIndex);

        int bottomSearchIndex = startIndex;
        int topSearchIndex = endIndex - 1;
        boolean bottomFound = false;
        boolean topFound = false;

        while (bottomSearchIndex <= topSearchIndex) {
            comparisons++;
            if (!(list.get(bottomSearchIndex).compareTo(pivotValue) > 0)) {
                bottomSearchIndex++;
            } else {
                bottomFound = true;
            }
            comparisons++;
            if (!(list.get(topSearchIndex).compareTo(pivotValue) < 0)) {
                topSearchIndex--;
            } else {
                topFound = true;
            }

            if (bottomFound && topFound) {
                T swap = list.get(bottomSearchIndex);
                list.set(bottomSearchIndex, list.get(topSearchIndex));
                list.set(topSearchIndex, swap);
                bottomFound = false;
                topFound = false;
            }
        }

        list.set(endIndex, list.get(bottomSearchIndex));
        list.set(bottomSearchIndex, pivotValue);

        if (!(startIndex == bottomSearchIndex)) {
            helper(list, startIndex, bottomSearchIndex - 1, chooser, depth + 1);
        }
        if (!(endIndex == topSearchIndex)) {
            helper(list, bottomSearchIndex + 1, endIndex, chooser, depth + 1);
        }
    }
}
