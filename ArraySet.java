package assign03;

import java.util.Collection;
import java.util.Comparator;

/**
 * A generic class that implements the set interface using an array.
 * 
 * This class provides a implementation of a set, allowing for the storage of
 * unique elements of any reference type while overriding standard set
 * operations.
 *
 * @author Jaron Burton & Jon Moses
 * @version 2026-05-27
 */

public class ArraySet<E> implements Set<E> {

	private E[] backingArray;
	private int length;
	private int size;
	private Comparator<? super E> cmp;

	@SuppressWarnings("unchecked")
	public ArraySet() {
		this.length = 8;
		backingArray = (E[]) new Object[length];
		this.size = 0;
		this.cmp = (obj1, obj2) -> ((Comparable<? super E>) obj1).compareTo(obj2);
	}

	public ArraySet(Comparator<? super E> cmp) {
		this.length = 8;
		backingArray = (E[]) new Object[length];
		this.size = 0;
		this.cmp = cmp;
	}

	@Override
	public void add(E item) {
		int index = binarySearch(item);

		if (index < size && cmp.compare(backingArray[index], item) == 0) {
			return;
		}

		if (size >= backingArray.length) {
			this.length *= 2;
			E[] tempArray = (E[]) new Object[this.length];
			for (int i = 0; i < size; i++) {
				tempArray[i] = backingArray[i];
			}
			backingArray = tempArray;
		}
		for (int i = size; i > index; i--) {
			backingArray[i] = backingArray[i - 1];
		}
		backingArray[index] = item;
		size++;
	}

	@Override
	public E remove(E item) {
		E itemToBeReturned = null;
		for (int i = 0; i < size; i++) {
			if (cmp.compare(item, backingArray[i]) == 0) {
				itemToBeReturned = backingArray[i];

				for (int j = i; j < backingArray.length - 1; j++) {
					backingArray[j] = backingArray[j + 1];
				}
				size--;
			}
		}

		return itemToBeReturned;
	}

	@Override
	public boolean contains(E item) {
		if (size == 0) {
			return false;
		}

		int binarySearchIndex = binarySearch(item);

		if (binarySearchIndex >= size) {
			return false;
		}

		return cmp.compare(backingArray[binarySearchIndex], item) == 0;
	}

	@Override
	public boolean containsAll(Collection<? extends E> items) {

		for (E item : items) {
			if (this.contains(item)) {
				;
			} else {
				return false;
			}
		}
		return true;
	}

	@Override
	public Object[] toArray() {
		E[] returnArray = (E[]) new Object[size];
		for (int i = 0; i < size; i++) {
			returnArray[i] = backingArray[i];
		}
		return returnArray;
	}

	@Override
	public int size() {
		return this.size;
	}

	@Override
	public boolean isEmpty() {
		return (this.size == 0);
	}

	@Override
	public void clear() {
		this.size = 0;
	}

	/**
	 * Searches the array for the specified item using the binary search algorithm.
	 * 
	 * @param item - a generic object to allow comparison
	 * @return int - return an integer representing the items value relative to the
	 *         given item.
	 */
	private int binarySearch(E item) {
		int low = 0;
		int high = size;

		while (low < high) {
			int mid = low + (high - low) / 2;
			int result = cmp.compare(item, backingArray[mid]);
			if (result == 0) {
				return mid;
			} else if (result < 0) {
				high = mid;
			} else {
				low = mid + 1;
			}
		}
		return low;
	}

}
