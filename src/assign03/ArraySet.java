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

	/**
	 * Default constructor for ArraySet. Orders the Set using its natural ordering
	 *
	 */
	public ArraySet() {
		this.length = 8;
		backingArray = (E[]) new Object[length];
		this.size = 0;
		this.cmp = (obj1, obj2) -> ((Comparable<? super E>) obj1).compareTo(obj2);
	}

	/**
	 * Constructor that takes a custom comparator to define a custom ordering
	 * 
	 * @param cmp - the functor that defines the desired order
	 */
	@SuppressWarnings({ "unchecked" })
	public ArraySet(Comparator<? super E> cmp) {
		this.length = 8;
		backingArray = (E[]) new Object[length];
		this.size = 0;
		this.cmp = cmp;
	}

	/**
	 * adds an item to the array set. Won't add a duplicate. Adds the item to the
	 * list in the appropriate spot to keep the list sorted.
	 * 
	 * @param item - The item to be added to the list.
	 */
	@SuppressWarnings({ "unchecked" })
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

	/**
	 * Removes an item from the set if it exists.
	 * 
	 * @param item - The item to remove from the set.
	 * @return the item removed if it exists, null otherwise.
	 */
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

	/**
	 * Checks if an item is in the set.
	 * 
	 * @param item - the item to be checked for in the set
	 * @return true if the item exists in the list, false otherwise
	 */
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

	/**
	 * Checks if all the items in a given collection exist in this set.
	 * 
	 * @param items - a collection of items to check for in the set
	 * @return true if all the items in the collection that was passed exist in this
	 *         set, false otherwise
	 */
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
	
	/**
	 * Returns the set as an array of Objects. 
	 * 
	 * @return an array of Objects
	 */
	@Override
	public Object[] toArray() {
		E[] returnArray = (E[]) new Object[size];
		for (int i = 0; i < size; i++) {
			returnArray[i] = backingArray[i];
		}
		return returnArray;
	}

	/**
	 * getter for size
	 * 
	 * @return the size of this array (number of elements)
	 */
	@Override
	public int size() {
		return this.size;
	}

	/**
	 * checks if the array is empty
	 */
	@Override
	public boolean isEmpty() {
		return (this.size == 0);
	}

	/**
	 * sets the size to zero, does not erase the existing elements, it just sets
	 * size to zero so they become innacessible
	 */
	@Override
	public void clear() {
		this.size = 0;
	}

	/**
	 * Searches the array for the specified item using the binary search algorithm.
	 * 
	 * 
	 * @param item - a generic object to allow comparison
	 * @return int - return an integer representing the index that a given element
	 *         would be located in the set given the ordering defined by the object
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
