package assign05;

import java.util.List;

/**
 * should select a random element as the pivot
 */
public class RandomPivotChooser<E extends Comparable<? super E>> implements PivotChooser<E> {

	@Override
	public int getPivotIndex(List<E> list, int leftIndex, int rightIndex) {
		int randomNum = leftIndex + (int) (Math.random() * ((rightIndex - leftIndex) + 1));
		return randomNum;
	}

}
