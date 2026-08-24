package assign06;

import java.util.NoSuchElementException;

public class LinkedListStack<E> implements Stack<E>{
	SinglyLinkedList<E> backingList;
	
	public LinkedListStack() {
		this.backingList = new SinglyLinkedList<E>();
	}
	
	/**
	 * empties the stack
	 */
	@Override
	public void clear() {
		backingList.clear();
	}

	/**
	 * returns true if the list is empty, false otherwise
	 */
	@Override
	public boolean isEmpty() {
		return backingList.isEmpty();
	}
	
	/**
	 * returns the next element in the stack, but does not remove it.
	 */
	@Override
	public E peek() throws NoSuchElementException {
		return backingList.getFirst();
	}
	
	/**
	 * returns the next element in the stack, and removes it from the stack
	 */
	@Override
	public E pop() throws NoSuchElementException {
		return backingList.deleteFirst();
	}
	
	/**
	 * puts and element in the front of the stack
	 */
	@Override
	public void push(E element) {
		backingList.insertFirst(element);
	}
	
	/**
	 * returns the size of the stack
	 */
	@Override
	public int size() {
		return backingList.size();
	}
}
