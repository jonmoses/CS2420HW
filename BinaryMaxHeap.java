package assign10;

import java.util.Comparator;
import java.util.NoSuchElementException;

import assign06.List;

public class BinaryMaxHeap<E extends Comparable<? super E>> implements PriorityQueue<E> {

	E[] backingArray;
	int size;
	int capacity;
	Comparator<? super E> cmp;

	public BinaryMaxHeap() {
		capacity = 8;
		size = 0;
		cmp = (o1, o2) -> o1.compareTo(o2);
		backingArray = (E[]) new Object[capacity];
	}

	public BinaryMaxHeap(Comparator<? super E> cmp) {

	}

	public BinaryMaxHeap(List<? extends E> list) {

	}

	public BinaryMaxHeap(List<? extends E> list, Comparator<? super E> cmp) {
	}

	@Override
	public void add(E item) {
		if (size == capacity - 1) {
			capacity *= 2;
			E[] newBackingArray = (E[]) new Object[capacity];
			for (int i = 1; i <= size; i++) {
				newBackingArray[i] = backingArray[i];
			}
			backingArray = newBackingArray;
		}
		backingArray[size++] = item;
	}

	private void percolateUp(int index) {
		if (comparable) {
			while (backingArray[index].compareTo)
		}
	}

	private void swap(int index1, int index2) {
		E temp = backingArray[index1];
		backingArray[index1] = backingArray[index2];
		backingArray[index2] = temp;
	}

	@Override
	public E peek() throws NoSuchElementException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public E extract() throws NoSuchElementException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub

	}

	@Override
	public Object[] toArray() {
		// TODO Auto-generated method stub
		return null;
	}

}
