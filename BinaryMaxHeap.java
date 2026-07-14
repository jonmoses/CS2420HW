package assign10;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;


public class BinaryMaxHeap<E> implements PriorityQueue<E> {

	private E[] backingArray;
	private int size;
	private int capacity;
	private Comparator<? super E> cmp;

	public BinaryMaxHeap() {
		capacity = 8;
		size = 0;

		cmp = (o1, o2) -> ((Comparable<? super E>) o1).compareTo(o2);
		backingArray = (E[]) new Object[capacity];
	}

	public BinaryMaxHeap(Comparator<? super E> cmp) {
		capacity = 8;
		size = 0;
		this.cmp = cmp;
		backingArray = (E[]) new Object[capacity];

	}

	public BinaryMaxHeap(List<? extends E> list) {
		capacity = 8;
		size = 0;
		cmp = (o1, o2) -> ((Comparable<E>) o1).compareTo(o2);
		backingArray = (E[]) new Object[capacity];
		buildMaxHeap(list);

	}

	public BinaryMaxHeap(List<? extends E> list, Comparator<? super E> cmp) {
		capacity = 8;
		size = 0;
		this.cmp = cmp;
		backingArray = (E[]) new Object[capacity];
		buildMaxHeap(list);
	}

	private void buildMaxHeap(List list) {
		size = list.size();
		fillBackingArray(list);
		for (int i = size / 2; i >= 1; i--) {
			percolateDown(i);
		}
	}

	private void fillBackingArray(List<E> list) {

		E[] newBackingArray = (E[]) new Object[capacity];
		for (int i = 1; i <= list.size(); i++) {
			newBackingArray[i] = list.get(i);
		}
		backingArray = newBackingArray;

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
		size++;
		backingArray[size] = item;
		percolateUp(size);
	}

	private void percolateUp(int index) {

		while (cmp.compare(backingArray[index], backingArray[Math.floorDiv(index, 2)]) > 0) {
			if (index == 1) {
				return;
			}
			swap(index, index / 2);
			index = Math.floorDiv(index, 2);
		}

	}

	private void percolateDown(int index) {

		while (cmp.compare(backingArray[index], backingArray[index * 2]) < 0
				|| cmp.compare(backingArray[index], backingArray[(index * 2) + 1]) < 0) {

			swap(index, smallerChild(index));
			index = smallerChild(index);
			if (index * 2 > capacity) {
				return;
			}
		}
	}

	private int smallerChild(int index) {
		if (cmp.compare(backingArray[index * 2], backingArray[(index * 2) + 1]) > 0) {
			return index * 2;

		}
		return (index * 2) + 1;

	}

	private void swap(int index1, int index2) {
		E temp = backingArray[index1];
		backingArray[index1] = backingArray[index2];
		backingArray[index2] = temp;
	}

	@Override
	public E peek() throws NoSuchElementException {
		if (size == 0) {
			throw new NoSuchElementException();
		}
		return backingArray[1];
	}

	@Override
	public E extract() throws NoSuchElementException {
		E temp = peek();

		remove();
		return temp;
	}

	private void remove() {
		backingArray[1] = backingArray[size];
		size--;
		percolateDown(1);
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public void clear() {
		size = 0;
		capacity = 8;
		backingArray = (E[]) new Object[capacity];
	}

	@Override
	public Object[] toArray() {
		E[] returnArray = (E[]) new Object[size];
		for (int i = 0; i < size; i++) {
			returnArray[i] = backingArray[i + 1];
		}
		return returnArray;
	}

}
