package assign08;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class BinarySearchTree<Type extends Comparable<? super Type>> implements SortedSet<Type> {
	BinaryNode root = null;
	private int size = 0;

	@Override
	public Iterator<Type> iterator() {
		return new BSTIterator();
	}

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

	@Override
	public void addAll(Collection<? extends Type> items) {
		for (Type item : items) {
			this.add(item);
		}

	}

	@Override
	public boolean contains(Type item) {
		if (root == null) {
			return false;
		}
		return root.contains(item);
	}

	@Override
	public boolean remove(Type item) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Type first() throws NoSuchElementException {
		return root.getLeftmostNode().getData();
	}

	@Override
	public Type last() throws NoSuchElementException {

		return root.getRightmostNode().getData();
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		return root == null;
	}

	@Override
	public void clear() {
		root = null;
	}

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

		public void setPrevious(BinaryNode previousNode) {
			this.previous = previousNode;
		}

		public BinaryNode getPrevious() {
			return this.previous;
		}

		public boolean contains(Type item) {
			if (this.data.equals(item)) {
				return true;
			} else if (this.data.compareTo(item) > 0 && leftChild != null) {
				return leftChild.contains(item);
			} else if (this.data.compareTo(item) < 0 && rightChild != null) {
				return rightChild.contains(item);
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

		public void insert(Type item) {
			if ((this.data.compareTo(item) < 0)) {
				if (rightChild == null) {
					rightChild = new BinaryNode(item);
					rightChild.setPrevious(this);

				}
				rightChild.insert(item);
			} else if ((this.data.compareTo(item) > 0)) {
				if (leftChild == null) {
					leftChild = new BinaryNode(item);
					leftChild.setPrevious(this);

				}
				leftChild.insert(item);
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
			if (leftChild != null) {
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

		public void remove() {
			if (rightChild == null && leftChild == null) {
				if (this.equals(previous.rightChild)) {
					previous.setRightChild(null);
				} else {
					previous.setLeftChild(null);
				}
			} else {
				BinaryNode successor;
				successor = this.rightChild.getLeftmostNode();
				if (this.equals(previous.rightChild)) {
					previous.setRightChild(successor);
				} else {
					previous.setLeftChild(successor);
				}
				if (successor.rightChild != null) {
					successor.previous.leftChild = successor.rightChild;
				}
				successor.leftChild = this.leftChild;
				successor.rightChild = this.rightChild;

			}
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

	/*
	 * Custom iterator for going through a BST
	 */
	private class BSTIterator implements Iterator<Type> {
		BinaryNode next = root.getLeftmostNode();
		boolean canRemove = false;
		BinaryNode current = null;

		@Override
		public boolean hasNext() {
			return next != null;
		}

		public Type next() {
			if (!hasNext()) {
				throw new NoSuchElementException("there aren't more elements");
			}
			current = next;
			if (current.rightChild != null) {
				next = current.rightChild.getLeftmostNode();
			} else if (current.rightChild == null && current.previous.leftChild.equals(current)) {
				next = current.previous;
			} else {
				BinaryNode temp = current.previous;
				while (!temp.previous.leftChild.equals(temp)) {
					if (temp.previous == null) {
						next = null;
					}
					temp = temp.previous;
				}
				next = temp;
			}
			canRemove = true;
			return current.getData();
		}

		public void remove() {
			if (canRemove) {
				current.remove();
				canRemove = false;
			}
			if (!canRemove) {
				throw new IllegalStateException("cannot remove item");
			}
		}

	}

}
