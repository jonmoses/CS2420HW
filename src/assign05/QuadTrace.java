package assign05;

import java.util.ArrayList;
import java.util.List;

/** Prints each partition's range and where the pivot landed, for descending input. */
public class QuadTrace {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        for (int v = 16; v >= 1; v--) l.add(v);
        System.out.println("start: " + l);
        helper(l, 0, l.size() - 1, new MedianOfThreePivotChooser<>());
        System.out.println("final: " + l);
    }

    static <T extends Comparable<? super T>> void helper(List<T> list, int startIndex, int endIndex,
            PivotChooser<T> chooser) {
        if (list.size() <= 1 || startIndex >= endIndex) return;

        int pivotIndex = chooser.getPivotIndex(list, startIndex, endIndex);
        T temp = list.get(endIndex);
        list.set(endIndex, list.get(pivotIndex));
        list.set(pivotIndex, temp);
        T pivotValue = list.get(endIndex);

        int bottomSearchIndex = startIndex;
        int topSearchIndex = endIndex - 1;
        boolean bottomFound = false, topFound = false;

        while (bottomSearchIndex <= topSearchIndex) {
            if (!(list.get(bottomSearchIndex).compareTo(pivotValue) > 0)) bottomSearchIndex++;
            else bottomFound = true;
            if (!(list.get(topSearchIndex).compareTo(pivotValue) < 0)) topSearchIndex--;
            else topFound = true;
            if (bottomFound && topFound) {
                T swap = list.get(bottomSearchIndex);
                list.set(bottomSearchIndex, list.get(topSearchIndex));
                list.set(topSearchIndex, swap);
                bottomFound = false; topFound = false;
            }
        }
        list.set(endIndex, list.get(bottomSearchIndex));
        list.set(bottomSearchIndex, pivotValue);

        int leftSize = bottomSearchIndex - startIndex;
        int rightSize = endIndex - bottomSearchIndex;
        System.out.printf("range[%2d..%2d] size=%2d  pivot=%-3s landed@%2d  -> leftSize=%d rightSize=%d%n",
            startIndex, endIndex, endIndex - startIndex + 1, pivotValue, bottomSearchIndex, leftSize, rightSize);

        if (!(startIndex == bottomSearchIndex)) helper(list, startIndex, bottomSearchIndex - 1, chooser);
        if (!(endIndex == topSearchIndex)) helper(list, bottomSearchIndex + 1, endIndex, chooser);
    }
}
