package assign06;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Assignment 6 for CS2420 Summer 2026
 * 
 * @version 06/16/2026
 * @author jonmoses
 * @param <E>
 */
public class SinglyLinkedList<E> implements List<E> {
	Node head;
	int size;

	/**
	 * Creates an empty linked list.
	 */
	public SinglyLinkedList() {
		this.head = null;
		this.size = 0;
	}

	/**
	 * Inserts the given element at the beginning of the list.
	 *
	 * @param element the element to insert
	 */
	@Override
	public void insertFirst(E element) {
		Node newNode = new Node(element, head);
		this.head = newNode;
		size++;
	}

	/**
	 * Inserts the given element at the specified index in the list.
	 *
	 * @param index   the position at which to insert the element
	 * @param element the element to insert
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than the
	 *                                   size
	 */
	@Override
	public void insert(int index, E element) throws IndexOutOfBoundsException {
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		}
		if (index == 0) { // inserting at the front
			insertFirst(element);
			return;
		}

		Node nodeAtIndex = head;
		for (int i = 0; i < index - 1; i++) {
			nodeAtIndex = nodeAtIndex.next();
		}

		Node newNode = new Node(element, nodeAtIndex.next());
		nodeAtIndex.setNext(newNode);
		size++;

	}

	/**
	 * Returns the first element in the list.
	 *
	 * @return the first element
	 * @throws NoSuchElementException if the list is empty
	 */
	@Override
	public E getFirst() throws NoSuchElementException {
		if (size == 0) {
			throw new NoSuchElementException("List is empty");
		}
		return this.head.data();
	}

	/**
	 * Returns the element at the index in the list.
	 *
	 * @param index the position of the element to return
	 * @return the element at the given index
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than or
	 *                                   equal to the size
	 */
	@Override
	public E get(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException();
		}
		Node currentNode = head;
		for (int i = 0; i < index; i++) {
			currentNode = currentNode.next();
		}
		return currentNode.data();
	}

	/**
	 * Removes and returns the first element in the list.
	 *
	 * @return the element removed
	 * @throws NoSuchElementException if the list is empty
	 */
	@Override
	public E deleteFirst() throws NoSuchElementException {
		if (size == 0) {
			throw new NoSuchElementException("List is empty");
		}

		E returnValue = head.data;
		head = head.next();
		size--;
		return returnValue;
	}

	/**
	 * Removes and returns the element at the specified index in the list.
	 *
	 * @param index the position of the element to remove
	 * @return the element that got removed
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than or
	 *                                   equal to the size
	 */
	@Override
	public E delete(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException();
		}
		E returnVal;
		if (index == 0) {
			return deleteFirst();
		} else {
			Node currentNode = head;
			for (int i = 0; i < index - 1; i++) {
				currentNode = currentNode.next();
			}
			returnVal = currentNode.next().data();
			currentNode.setNext(currentNode.next().next());
		}
		size--;
		return returnVal;

	}

	/**
	 * Returns the index of the first occurrence of the given element in the list.
	 *
	 * @param element the element to search for
	 * @return the index of the element, or -1 if not found
	 */
	@Override
	public int indexOf(E element) {
		Node currentNode = head;
		for (int i = 0; i < size; i++) {
			if (currentNode.data().equals(element)) {
				return i;
			} else {
				currentNode = currentNode.next();
			}
		}
		return -1;
	}

	/**
	 * Returns the number of elements in the list.
	 *
	 * @return the size of the list
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Returns whether the list contains no elements.
	 *
	 * @return true if the list is empty, false otherwise
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Removes all elements from the list, leaving it empty.
	 */
	@Override
	public void clear() {
		head = null;
		size = 0;
	}

	/**
	 * Returns an array containing all elements in the list in order.
	 *
	 * @return an array of the list's elements
	 */
	@Override
	public Object[] toArray() {
		Object[] returnArr = new Object[size];
		Node currentNode = head;
		for (int i = 0; i < size; i++) {
			returnArr[i] = currentNode.data();
			currentNode = currentNode.next();
		}
		return returnArr;
	}

	/**
	 * Returns an iterator over the elements in the list.
	 *
	 * @return an iterator for the list
	 */
	@Override
	public Iterator<E> iterator() {
		return new LinkedListIterator<E>();
	}

	/**
	 * Removes an element from the list.
	 *
	 * @return the removed element
	 */
	public E remove() {
		return null;

	}

	private class Node {
		private E data;
		private Node next;

		/**
		 * Creates a node with the given data and next node
		 *
		 * @param data the element stored in this node
		 * @param next the next node in the list
		 */
		public Node(E data, Node next) {
			this.data = data;
			this.next = next;
		}

		/**
		 * Returns the next node in the list.
		 *
		 * @return the next node
		 */
		public Node next() {
			return next;
		}

		/**
		 * Returns the element stored in this node.
		 *
		 * @return the element
		 */
		public E data() {
			return data;
		}

		/**
		 * Sets the next node in the list.
		 *
		 * @param next the node to set as the next node
		 */
		public void setNext(Node next) {
			this.next = next;
		}
	}

	/**
	 * An iterator for the linked list
	 */
	private class LinkedListIterator<E> implements Iterator<E> {
		Node next = head;
		Node previous = null;
		Node previousPrevious = null;
		boolean canRemove = false;

		/**
		 * Returns whether there are more elements to iterate over.
		 *
		 * @return true if there is a next element, false otherwise
		 */
		@Override
		public boolean hasNext() {
			return next != null;
		}

		/**
		 * Returns the next element in the iteration and advances the iterator.
		 *
		 * @return the next element
		 */
		@Override
		public E next() {
			E returnVal = (E) next.data;
			previousPrevious = previous;
			previous = next;
			next = next.next();
			canRemove = true;
			return returnVal;

		}

		/**
		 * Removes from the list the last element returned by this iterator.
		 *
		 * @throws IllegalStateException if next has not been called, or remove has
		 *                               already been called since the last call to next
		 */
		public void remove() {
			if (!canRemove) {
				throw new IllegalStateException();
			}
			if (previousPrevious == null) {
				head = next;
			} else {
				previousPrevious.setNext(next);
			}
			previous = previousPrevious;
			size--;
			canRemove = false;

		}

	}

}
