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
		cmp = (o1, o2) -> ((Comparable<? super E>) o1).compareTo(o2);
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

	private void buildMaxHeap(List<? extends E> list) {
		size = list.size();
		fillBackingArray(list);
		for (int i = size / 2; i >= 1; i--) {
			percolateDown(i);
		}
	}

	private void fillBackingArray(List<? extends E> list) {
		while (capacity <= list.size()) {
			capacity *= 2;
		}

		backingArray = (E[]) new Object[capacity];
		for (int i = 1; i <= list.size(); i++) {
			backingArray[i] = list.get(i - 1);
		}
	}

	@Override
	public void add(E item) {
		if (size >= capacity - 1) {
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
		while (index > 1 && cmp.compare(backingArray[index], backingArray[index / 2]) > 0) {
			swap(index, index / 2);
			index = index / 2;
		}
	}

	private void percolateDown(int index) {
		while (index * 2 <= size) {
			int largerChildIdx = largerChild(index);

			if (cmp.compare(backingArray[index], backingArray[largerChildIdx]) >= 0) {
				break;
			}

			swap(index, largerChildIdx);
			index = largerChildIdx;
		}
	}

	private int largerChild(int index) {
		int left = index * 2;
		int right = left + 1;

		if (right > size) {
			return left;
		}

		if (cmp.compare(backingArray[left], backingArray[right]) > 0) {
			return left;
		}
		return right;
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
		if (size == 0) {
			return;
		}
		backingArray[1] = backingArray[size];
		backingArray[size] = null;
		size--;
		if (size > 0) {
			percolateDown(1);
		}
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
