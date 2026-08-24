package assign05;

import java.util.List;

/**
 * should select the first element as the pivot.
 */
public class FirstPivotChooser<E extends Comparable<? super E>> implements PivotChooser<E> {

	@Override
	public int getPivotIndex(List<E> list, int leftIndex, int rightIndex) {
		return leftIndex;
	}

}
