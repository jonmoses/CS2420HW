package assign08;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Represents a Binary Search Tree implementation of the SortedSet interface.
 * Elements are stored in sorted order according to their natural ordering.
 * Duplicate elements are not allowed.
 *
 * This implementation supports insertion, removal, searching, and in-order
 * traversal using an iterator.
 *
 * @author Jaron Burton & Jon Moses
 * @version July 2026
 */

public class BinarySearchTree<Type extends Comparable<? super Type>> implements SortedSet<Type> {
	private BinaryNode root = null;
	private int size = 0;

	/**
	 * Creates and returns an iterator that traverses the tree in sorted order.
	 *
	 * @return an iterator over the elements in ascending order
	 */
	@Override
	public Iterator<Type> iterator() {
		return new BSTIterator();
	}

	/**
	 * Adds the specified item to the tree if it is not already present.
	 *
	 * @param item the element to add
	 * @return true if the item was added, false if it already existed
	 */
	@Override
	public boolean add(Type item) {
		if (root == null) {
			root = new BinaryNode(item);
			size++;
			return true;
		}
		if (root.contains(item)) {
			return false;
		}
		root.insert(item);
		size++;
		return true;
	}

	/**
	 * Adds every element in the specified collection to the tree.
	 *
	 * @param items the collection of elements to add
	 */
	@Override
	public void addAll(Collection<? extends Type> items) {
		for (Type item : items) {
			this.add(item);
		}

	}

	/**
	 * Determines whether the specified item exists in the tree.
	 *
	 * @param item the element to search for
	 * @return true if the item exists; false otherwise
	 */
	@Override
	public boolean contains(Type item) {
		if (root == null) {
			return false;
		}
		return root.contains(item);
	}

	/**
	 * Removes the specified item from the tree if it exists.
	 *
	 * @param item the element to remove
	 * @return true if the item was removed; false otherwise
	 */
	@Override
	public boolean remove(Type item) {
		if (root == null) {
			return false;
		}

		boolean removed = root.remove(item);
		if (removed) {
			size--;
		}
		return removed;
	}

	/**
	 * Returns the smallest element stored in the tree.
	 *
	 * @return the minimum element
	 * @throws NoSuchElementException if the tree is empty
	 */
	@Override
	public Type first() throws NoSuchElementException {
		if (root == null) {
			throw new NoSuchElementException();
		}
		return root.getLeftmostNode().getData();
	}

	/**
	 * Returns the largest element stored in the tree.
	 *
	 * @return the maximum element
	 * @throws NoSuchElementException if the tree is empty
	 */
	@Override
	public Type last() throws NoSuchElementException {
		if (root == null)
			throw new NoSuchElementException();

		return root.getRightmostNode().getData();
	}

	/**
	 * Returns the number of elements stored in the tree.
	 *
	 * @return the tree size
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Determines whether the tree contains any elements.
	 *
	 * @return true if the tree is empty; false otherwise
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Removes all elements from the tree.
	 */
	@Override
	public void clear() {
		root = null;
		size = 0;
	}

	/**
	 * Represents a single node within the binary search tree. Each node stores a
	 * value, references to its children, and a reference to its parent.
	 */
	private class BinaryNode {

		private Type data;

		private BinaryNode leftChild;

		private BinaryNode rightChild;

		private BinaryNode previous;

		/**
		 * Creates a new binary node, given references to children.
		 * 
		 * @param data       - data to be housed in this node
		 * @param leftChild  - reference to this node's left child
		 * @param rightChild - reference to this node's right child
		 */
		public BinaryNode(Type data, BinaryNode leftChild, BinaryNode rightChild) {
			this.data = data;
			this.leftChild = leftChild;
			this.rightChild = rightChild;
		}

		/**
		 * Sets this node's parent.
		 *
		 * @param previousNode the new parent node
		 */
		public void setPrevious(BinaryNode previousNode) {
			this.previous = previousNode;
		}

		/**
		 * Returns this node's parent.
		 *
		 * @return the parent node
		 */
		public BinaryNode getPrevious() {
			return this.previous;
		}

		/**
		 * Determines whether the specified item exists in the subtree rooted at this
		 * node.
		 *
		 * @param item the item to locate
		 * @return true if the item exists; false otherwise
		 */
		public boolean contains(Type item) {
			BinaryNode current = this;

			while (current != null) {
				int cmp = current.data.compareTo(item);

				if (cmp == 0) {
					return true;
				} else if (cmp > 0) {
					current = current.leftChild;
				} else {
					current = current.rightChild;
				}
			}

			return false;
		}

		/**
		 * Creates a new binary node, with null references to children.
		 * 
		 * @param data - data to be housed in this node
		 */
		public BinaryNode(Type data) {
			this(data, null, null);
		}

		/**
		 * Getter for the data housed in this node.
		 * 
		 * @return the node's data
		 */
		public Type getData() {
			return data;
		}

		/**
		 * Inserts the specified item into the subtree rooted at this node.
		 *
		 * @param item the item to insert
		 */
		public void insert(Type item) {
			BinaryNode current = this;

			while (true) {
				int cmp = current.data.compareTo(item);

				if (cmp > 0) {
					if (current.leftChild == null) {
						current.leftChild = new BinaryNode(item);
						current.leftChild.setPrevious(current);
						return;
					}
					current = current.leftChild;
				} else if (cmp < 0) {
					if (current.rightChild == null) {
						current.rightChild = new BinaryNode(item);
						current.rightChild.setPrevious(current);
						return;
					}
					current = current.rightChild;
				} else {
					return;
				}
			}
		}

		/**
		 * Setter for the data housed in this node.
		 * 
		 * @param data - the node's data to be (re)set
		 */
		public void setData(Type data) {
			this.data = data;
		}

		/**
		 * Getter for this node's left child reference.
		 * 
		 * @return reference to this node's left child
		 */
		public BinaryNode getLeftChild() {
			return leftChild;
		}

		/**
		 * Setter for this node's left child reference.
		 * 
		 * @param leftChild - reference of this node's left child to be (re)set
		 */
		public void setLeftChild(BinaryNode leftChild) {
			this.leftChild = leftChild;
			if (leftChild != null) {
				leftChild.setPrevious(this);
			}
		}

		/**
		 * Getter for this node's right child reference.
		 * 
		 * @return reference to this node's right child
		 */
		public BinaryNode getRightChild() {
			return rightChild;
		}

		/**
		 * Setter for this node's right child reference.
		 * 
		 * @param leftChild - reference of this node's right child to be (re)set
		 */
		public void setRightChild(BinaryNode rightChild) {
			this.rightChild = rightChild;
			if (rightChild != null) {
				rightChild.setPrevious(this);
			}
		}

		/**
		 * Getter for the leftmost node in the binary tree rooted at this node.
		 * 
		 * @return reference to the leftmost node in the binary tree rooted at this node
		 */
		public BinaryNode getLeftmostNode() {
			if (this.leftChild == null) {
				return this;
			} else {
				return leftChild.getLeftmostNode();
			}
		}

		/**
		 * Getter for the rightmost node in the binary tree rooted at this node.
		 *
		 * @return reference to the rightmost node in the binary tree rooted at this
		 *         node
		 */
		public BinaryNode getRightmostNode() {
			if (this.rightChild == null) {
				return this;
			} else {
				return rightChild.getRightmostNode();
			}
		}

		/**
		 * Removes this node from the binary search tree while maintaining the binary
		 * search tree property.
		 */
		public void remove() {
			if (leftChild == null || rightChild == null) {
				BinaryNode successor = leftChild;
				if (successor == null) {
					successor = rightChild;
				}

				if (this == root) {
					root = successor;
					if (root != null) {
						root.setPrevious(null);
					}
					return;
				}

				if (this.equals(previous.getRightChild())) {
					previous.setRightChild(successor);
				} else {
					previous.setLeftChild(successor);
				}

			} else {
				BinaryNode successor = rightChild.getLeftmostNode();

				if (successor != rightChild) {
					successor.getPrevious().setLeftChild(successor.getRightChild());

					successor.setRightChild(rightChild);
				}
				successor.setLeftChild(leftChild);
				if (this == root) {
					root = successor;
					successor.setPrevious(null);
				} else if (previous.getLeftChild() == this) {
					previous.setLeftChild(successor);
				} else {
					previous.setRightChild(successor);
				}
			}
		}

		/**
		 * Removes the specified item from the subtree rooted at this node.
		 *
		 * @param item the element to remove
		 * @return true if the item was removed; false otherwise
		 */
		private boolean remove(Type item) {
			if (this.data.compareTo(item) == 0) {
				this.remove();
				return true;
			} else if ((this.data.compareTo(item) < 0)) {
				if (rightChild != null) {
					return rightChild.remove(item);
				} else {
					return false;
				}
			} else if ((this.data.compareTo(item) > 0)) {
				if (leftChild != null) {
					return leftChild.remove(item);

				} else {
					return false;
				}
			}
			return false;
		}

		/**
		 * Determines the height of the binary tree rooted at this node. The height of a
		 * tree is the length of the longest path to a leaf node. A tree with a single
		 * node is considered to have a height of zero.
		 * 
		 * @return the height of the binary tree rooted at this node
		 */
		public int height() {
			if (this.rightChild == null && this.leftChild == null) {
				return 0;
			} else {
				if (rightChild == null) {
					return 1 + leftChild.height();
				}
				if (leftChild == null || rightChild.height() > leftChild.height()) {
					return 1 + rightChild.height();
				} else {
					return 1 + leftChild.height();
				}
			}
		}

	}

	/**
	 * An iterator that traverses the binary search tree in ascending (in-order)
	 * order.
	 */
	private class BSTIterator implements Iterator<Type> {
		BinaryNode next;
		boolean canRemove = false;
		BinaryNode current = null;

		/**
		 * Constructs an iterator beginning at the smallest element in the tree.
		 */
		public BSTIterator() {
			if (root != null) {
				next = root.getLeftmostNode();
			} else {
				next = null;
			}
		}

		/**
		 * Determines whether another element exists.
		 *
		 * @return true if another element exists; false otherwise
		 */
		@Override
		public boolean hasNext() {
			return next != null;
		}

		/**
		 * Returns the next element in sorted order.
		 *
		 * @return the next element
		 * @throws NoSuchElementException if no more elements exist
		 */
		@Override
		public Type next() {
			if (!hasNext()) {
				throw new NoSuchElementException("There aren't more elements");
			}
			current = next;
			Type data = current.getData();

			if (current.getRightChild() != null) {
				next = current.getRightChild().getLeftmostNode();
			} else {
				BinaryNode temp = current.getPrevious();
				while (temp != null && current == temp.getRightChild()) {
					current = temp;
					temp = temp.getPrevious();
				}
				next = temp;
			}

			canRemove = true;
			return data;
		}

		/**
		 * Removes the most recently returned element from the tree.
		 *
		 * @throws IllegalStateException if next() has not been called or remove() has
		 *                               already been called after the most recent
		 *                               next()
		 */
		@Override
		public void remove() {
			if (!canRemove) {
				throw new IllegalStateException();
			}

			BinaryNode successor = next;

			current.remove();
			size--;

			next = successor;

			canRemove = false;
		}

	}

}
