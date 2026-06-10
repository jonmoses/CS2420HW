package assign05;

import java.util.List;

/**
 * should use the median-of-three strategy to select a pivot.
 */
public class MedianOfThreePivotChooser<E extends Comparable<? super E>> implements PivotChooser<E> {

	@Override
	public int getPivotIndex(List<E> list, int leftIndex, int rightIndex) {
		int midIndex = leftIndex + ((rightIndex - leftIndex) / 2);
		E leftValue = list.get(leftIndex);
		E midValue = list.get(midIndex);
		E rightValue = list.get(rightIndex);

		if (((leftValue.compareTo(rightValue) < 0 && leftValue.compareTo(midValue) > 0))
				|| ((leftValue.compareTo(rightValue) > 0 && leftValue.compareTo(midValue) < 0))) {
			return leftIndex;
		} else if (((rightValue.compareTo(leftValue) < 0 && rightValue.compareTo(midValue) > 0))
				|| ((rightValue.compareTo(leftValue) > 0 && rightValue.compareTo(midValue) < 0))) {
			return rightIndex;
		} else {
			return midIndex;
		}

	}

}
