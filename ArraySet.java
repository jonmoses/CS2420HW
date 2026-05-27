package assign03;

import java.util.Collection;
import java.util.Comparator;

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
		if (backingArray.length == size) {
			this.length *= 2;

			E[] tempArray = (E[]) new Object[length];
			for (int i = 0; i < backingArray.length; i++) {
				tempArray[i] = backingArray[i];
			}
			backingArray = tempArray;
		}
		int indexToInsert = this.binaryIndexFinder(item);
		for (int i = backingArray.length - 1; i >= indexToInsert; i--) {
			backingArray[i] = backingArray[i - 1];
		}
		backingArray[indexToInsert] = item;
		size += 1;
	}

	@Override
	public E remove(E item) {
		E itemToBeReturned = null;
		for (int i = 0; i < backingArray.length; i++) {
			if (backingArray[i].equals(item)) {
				itemToBeReturned = backingArray[i];
				for (int j = i; j < backingArray.length - 1; j++) {
					backingArray[i] = backingArray[j + 1];
				}
			}
		}
		return itemToBeReturned;
	}

	@Override
	public boolean contains(E item) {
		int binarySearchIndex = binarySearch(item);
		if (cmp.compare(backingArray[binarySearchIndex], item) == 0) {
			return true;
		}
		return false;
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
		return this.size == 0;
	}

	@Override
	public void clear() {
		this.size = 0;
	}

	@SuppressWarnings("unchecked")
	private int binaryIndexFinder(E item) {
		int arrMiddle = size / 2;
		int highIndex = size;
		int lowIndex = 0;

		while (highIndex >= lowIndex) {
			arrMiddle = highIndex - ((highIndex - lowIndex) / 2);
			E middleItem = backingArray[arrMiddle];
			
			if (cmp.compare(middleItem, item) == 0) {
				return arrMiddle;
			}
			if (cmp.compare(item, backingArray[arrMiddle-1]) > 0 && cmp.compare(item, backingArray[arrMiddle+1]) < 0)
				if (cmp.compare(item, middleItem) < 0) {
					return arrMiddle;
				}
				else {
					return arrMiddle + 1;
				}
					 
			if (((Comparable<? super E>) item).compareTo(backingArray[arrMiddle]) < 0) {

				highIndex = arrMiddle;

			}
			if (((Comparable<? super E>) item).compareTo(backingArray[arrMiddle]) > 0) {
				lowIndex = arrMiddle;

			}
		}
		return -1;
	}
	
	private int binarySearch(E item) {
		int arrMiddle = size / 2;
		int highIndex = size;
		int lowIndex = 0;

		while (highIndex >= lowIndex) {
			arrMiddle = highIndex - ((highIndex - lowIndex) / 2);
			E middleItem = backingArray[arrMiddle];
			
			if (cmp.compare(middleItem, item) == 0) {
				return arrMiddle;
			}
			if (cmp.compare(item, backingArray[arrMiddle-1]) > 0 && cmp.compare(item, backingArray[arrMiddle+1]) < 0)
				if (cmp.compare(item, middleItem) < 0) {
					return arrMiddle;
				}
				else {
					return arrMiddle + 1;
				}
					 
			if (((Comparable<? super E>) item).compareTo(backingArray[arrMiddle]) < 0) {

				highIndex = arrMiddle;

			}
			if (((Comparable<? super E>) item).compareTo(backingArray[arrMiddle]) > 0) {
				lowIndex = arrMiddle;

			}
		}
		return -1;



}
