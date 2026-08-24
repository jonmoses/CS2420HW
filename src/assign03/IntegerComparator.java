package assign03;

import java.util.Comparator;



/**
 * Helper comparator for our test cases. 
 */
public class IntegerComparator implements Comparator<Integer> {

	@Override
	public int compare(Integer o1, Integer o2) {
		return o1 - o2;
	}

}
