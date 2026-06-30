package assign08;

/**
 * Represents a generically-typed binary tree node. Each binary node contains
 * data, a reference to the left child, and a reference to the right child.
 * 
 * @author Prof. Parker and ??
 * @version June 28, 2024
 */
public class BinaryNode<Type> {

	private Type data;

	private BinaryNode<Type> leftChild;

	private BinaryNode<Type> rightChild;
	
	private BinaryNode<Type> previous;

	/**
	 * Creates a new binary node, given references to children.
	 * 
	 * @param data - data to be housed in this node
	 * @param leftChild - reference to this node's left child
	 * @param rightChild - reference to this node's right child
	 */
	public BinaryNode(Type data, BinaryNode<Type> leftChild, BinaryNode<Type> rightChild) {
		this.data = data;
		this.leftChild = leftChild;
		this.rightChild = rightChild;
	}
	
	public void setPrevious(BinaryNode<Type> previousNode) {
		this.previous = previousNode;
	}
	
	public BinaryNode<Type> getPrevious() {
		return this.previous;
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
	public BinaryNode<Type> getLeftChild() {
		return leftChild;
	}

	/**
	 * Setter for this node's left child reference.
	 * 
	 * @param leftChild - reference of this node's left child to be (re)set
	 */
	public void setLeftChild(BinaryNode<Type> leftChild) {
		this.leftChild = leftChild;
		rightChild.setPrevious(this);
	}

	/**
	 * Getter for this node's right child reference.
	 * 
	 * @return reference to this node's right child
	 */
	public BinaryNode<Type> getRightChild() {
		return rightChild;
	}

	/**
	 * Setter for this node's right child reference.
	 * 
	 * @param leftChild - reference of this node's right child to be (re)set
	 */
	public void setRightChild(BinaryNode<Type> rightChild) {
		this.rightChild = rightChild;
		rightChild.setPrevious(this);
	}

	/**
	 * Getter for the leftmost node in the binary tree rooted at this node.
	 * 
	 * @return reference to the leftmost node in the binary tree rooted at this node
	 */
	public BinaryNode<Type> getLeftmostNode() {
		if (this.leftChild == null) {
			return this;
		}
		else {
			return leftChild.getLeftmostNode();
		}
	}

	/**
	 * Getter for the rightmost node in the binary tree rooted at this node.
	 *
	 * @return reference to the rightmost node in the binary tree rooted at this node
	 */
	public BinaryNode<Type> getRightmostNode() {
		if (this.rightChild == null) {
			return this;
		}
		else {
			return rightChild.getLeftmostNode();
		}
	}
	
	
	public void remove() {
		if (rightChild == null && leftChild == null) {
			if (this.equals(previous.rightChild)) {
				previous.setRightChild(null);
			}
			else {
				previous.setLeftChild(null);
			}
		}
		else {
			BinaryNode<Type> successor;
			successor = this.rightChild.getLeftmostNode();
			if (this.equals(previous.rightChild)) {
				previous.setRightChild(successor);
			}
			else {
				previous.setLeftChild(successor);
			}
		}
	}

	/**
	 * Determines the height of the binary tree rooted at this node.
	 * The height of a tree is the length of the longest path to a leaf
	 * node. A tree with a single node is considered to have a height of zero.
	 * 
	 * @return the height of the binary tree rooted at this node
	 */
	public int height() {
		if (this.rightChild == null && this.leftChild == null) {
			return 1;
		}
		else {
			if (rightChild == null){
				return 1 + leftChild.height();
			}
			if (leftChild == null || rightChild.height() > leftChild.height()) {
				return 1 + rightChild.height();
			}
			else { 
				return 1 + leftChild.height();
			}
		}
	}
}