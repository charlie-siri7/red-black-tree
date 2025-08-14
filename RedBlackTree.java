public class RedBlackTree {
	static class Node {
		// Design choice: done to ensure you can access a node, its, parent, children, and values
		// Node variables
		Node parent;
		Node leftChild;
		Node rightChild;
		int value;
		String color;

		// Node constructor
		public Node(int inputValue, String color) {
			this.parent = null;
			this.leftChild = null;
			this.rightChild = null;
			this.value = inputValue;
			this.color = color;
		}
	}

	// The root node.
	Node root;

	// Design choice: insert is implemented with while loops going down the tree to ensure it only takes O(log(n)) time to insert.
	// Inserts a node into the tree.
	public void insert(int newValue) {	
			// Make new red node with black children
			Node newNode = new Node(newValue, "red");
			newNode.leftChild = new Node(-1, "black");
			newNode.rightChild = new Node(-1, "black");
	
			// Make new node root
			if (root == null) {
				// set root to new node and make it black if tree is empty.
				root = newNode;
				root.color = "black";
			} else {
				// store the root in temp
				Node temp = root;
				boolean whileRunning = true;
				/*
				 * loop runs until one of these: - temp goes past the last leaf node
				 * - left child doesn't exist - right child doesn't exist
				 */
				while (whileRunning) {
					if (temp.value > newValue) {
						if (temp.leftChild.value == -1) {
							// Balance when root is greater than the value to add
							temp.leftChild = newNode;
							newNode.parent = temp;
							balanceForAdd(newNode);
							whileRunning = false;
						}
						temp = temp.leftChild;
					} else if (temp.value < newValue) {
						if (temp.rightChild.value == -1) {
							// Balance when root is less than the value to add
							temp.rightChild = newNode;
							newNode.parent = temp;
							balanceForAdd(newNode);
							whileRunning = false;
						}
						temp = temp.rightChild;
					}
				}
			}
	
		}
	
		// Design choice: done to prevent the delete method from getting too lengthy
		// Swap the parent and child of the smallest node greater than another node (not a parameter)
		public static void swapSGparentAndChild(Node parent, Node child) {
			if (parent.rightChild == child) {
				parent.rightChild = child.leftChild;
			} else {
				parent.leftChild = child.leftChild;
			}
		}
	
		// Design choice: made to prevent repetitions of code common to larger methods
		// Swap values of 2 nodes
		public static void swapValues(Node node1, Node node2) {
			int oldNode1Value = node1.value;
			node1.value = node2.value;
			node2.value = oldNode1Value;
		}
	
		// Design choice: nodes are swapped after deletion to ensure the tree remains balanced.
		// Deletes a node with certain value from the tree.
		public void delete(int removedValue) {
			if (root != null) {
				// Search for temp - the item you want to remove from the tree
				Node temp = root;
				while (temp.value != -1 && temp.value != removedValue) {
					if (temp.value > removedValue) {
						temp = temp.leftChild;
					} else if (temp.value < removedValue) {
						temp = temp.rightChild;
					}
				}
	
				// If temp isn't empty
				if (temp.value != -1) {
					//find the smallest node greater than or equal to the node to remove
					Node smallestGreater = findSmallestGreater(temp);
	
					// Swap values of the node to remove and the smallest greater node.
					swapValues(temp, smallestGreater);
	
					// Remove next node
					Node sgParent = smallestGreater.parent;
					if (sgParent == null) {
						// Smallest greater node has no parent (it's the root)
						if (smallestGreater.leftChild.value == -1) {
							// SmallestGreater has left child - remove root
							root = null;
						} else {
							// There's a left child - put it in root position and make black, delete original parent
							root = smallestGreater.leftChild;
							root.color = "black";
							smallestGreater.parent = null;
						}
					} else {
						// Otherwise, smallest greater node has a parent.
						/*
						 * We must swap one of the smallestGreater's parent's
						 * children with the left child of smallestGreater.
						 */
						swapSGparentAndChild(sgParent, smallestGreater);
						smallestGreater.leftChild.parent = sgParent;
						String color = smallestGreater.leftChild.color
								+ smallestGreater.color;
						balanceForDelete(smallestGreater.leftChild, color); //balance the tree.
					}
				}
			}
	
		}
	
		// Design choice: this method is used to rotate a node's sibling, left nephew, and right nephew when the sibling and one of its children are red.
		// Rotate a node with its children
		private void rotateWithTwoRed(Node leftNephew, Node rightNephew,
				Node sibling, boolean equal) {
			// If equal (the sibling is the left child)
			if (equal) {
				// sibling is red but one of its children are red.
				if (leftNephew.color.equals("red")) {
					// Perform 1 rotate and change the left nephew's color to black
					rotate(sibling, "right");
					leftNephew.color = "black";
				} else {
					// Perform 2 rotations to balance the tree, and set the right nephew's left child to black.
					rotate(rightNephew, "left");
					rotate(rightNephew, "right");
					rightNephew.leftChild.color = "black";
				}
			} else {
				// sibling is red but one of its children are red.
				if (rightNephew.color.equals("red")) {
					// rotate sibling to the left and set it black
					rotate(sibling, "left");
					rightNephew.color = "black";
				} else {
					// rotate the sibling's left child left and right to make it black
					rotate(leftNephew, "right");
					rotate(leftNephew, "left");
					leftNephew.rightChild.color = "black";
				}
			}
		}
	
		// Design choice: this method is implemented recursively in order to switch the value you want to delete to be in the right position
		// There may be a deletion of a node with 1 or more children, so they must be swapped and colors must be adjusted
		// Balance the tree when a node is deleted
		private void balanceForDelete(Node node, String color) {	
			// If node is red-black, make the node black
			if (node.parent == null || color.equals("blackred")
					|| color.equals("redblack")) {
				node.color = "black";
			} else {
				Node parent = node.parent;
	
				// Get sibling of node to delete
				Node sibling = null;
				if (parent.leftChild == node) {
					sibling = parent.rightChild;
				} else {
					sibling = parent.leftChild;
				}
	
				// Left, right children of sibling
				Node leftNephew = sibling.leftChild;
				Node rightNephew = sibling.rightChild;
	
				// Sibling node and both its children are black.
				if (sibling.color.equals("black")
						&& leftNephew.color.equals("black")
						&& rightNephew.color.equals("black")) {
					// Make sibling red, make node black
					sibling.color = "red";
					node.color = "black";
					String c = parent.color + "black";
					// Balance on parent with the information that the node (one of its children) is black
					balanceForDelete(parent, c);
	
				} else if (sibling.color.equals("red")) {
					// Rotate and balance if sibling is red.
					if (parent.rightChild == sibling) {
						rotate(sibling, "left");
					} else {
						rotate(sibling, "right");
					}
					balanceForDelete(node, color);
	
				} else {
					rotateWithTwoRed(leftNephew, rightNephew, sibling,
							(parent.leftChild == sibling));
				}
			}
		}
	
		// Design choice: this method was made to save space in methods where the smallest greater node must be found.
		// Find the smallest node greater than the input node
		private static Node findSmallestGreater(Node node) {
			Node toReturn = node;
			if (node.rightChild.value != -1) {
				Node next = node.rightChild;
				while (next.leftChild.value != -1) {
					next = next.leftChild;
				}
				toReturn = next;
			}
			return toReturn;
		}
	
		// Design choice: Method made to rotate based on booleans to save repetivie code in several places where nodes need to be rotated and balanced.
		// Rotate node 1 or 2 times in an order specified by the user, and balance it afterwards
		public void rotateAndBalance(boolean leftRotate, boolean rightRotate,
				int first, Node node) {
			if (leftRotate && rightRotate) {
				/* If left and right rotate both true, do both and look at first to see which rotate
				 * will happen first
				 */
				if (first == 0) {
					rotate(node, "left");
					rotate(node, "right");
				} else {
					rotate(node, "right");
					rotate(node, "left");
				}
			// else, rotate once
			} else if (leftRotate) {
				rotate(node, "left");
			} else if (rightRotate) {
				rotate(node, "right");
			}
			balanceForAdd(node);
		}
	
		// Design choice: method made recursive calls in case several node swaps and color swaps are needed.
		// Balance tree when adding a node
		public void balanceForAdd(Node node) {
	
			// If no parent, then the node is the root.
			if (node.parent == null) {
				root = node;
				root.color = "black";
	
			} else if (!node.parent.color.equals("black")) {
				// Get uncle (the sibling of the node's parent)
				Node uncle = null;
				if (node.parent.parent.leftChild == node.parent) {
					uncle = node.parent.parent.rightChild;
				} else {
					uncle = node.parent.parent.leftChild;
				}
	
				// Balance operation if the node's uncle is red
				if (uncle.color.equals("red")) {
					node.parent.color = "black";
					uncle.color = "black";
					node.parent.parent.color = "red";
					balanceForAdd(node.parent.parent);
				} else {
					// If node's uncle is black, perform the proper rotateAndBalance call
					if (node.parent.leftChild == node
							&& node.parent.parent.leftChild == node.parent) {
						rotateAndBalance(false, true, 1, node.parent);
					} else if (node.parent.rightChild == node
							&& node.parent.parent.rightChild == node.parent) {
						rotateAndBalance(true, false, 0, node.parent);
					} else if (node.parent.rightChild == node
							&& node.parent.parent.leftChild == node.parent) {
						rotateAndBalance(true, true, 0, node);
					} else if (node.parent.leftChild == node
							&& node.parent.parent.rightChild == node.parent) {
						rotateAndBalance(true, true, 1, node);
					}
				}
			}
		}
	
		// Design choice: Single rotate method with the choice of left or right implemented to save space and increase flexibility
		// Rotate a node with its parents and/or children in a specified direction
		private void rotate(Node node, String direction) {
			Node parentNode = node.parent;
			Node childNode;
			if (direction.equals("left")) {
				// Store left child of node
				childNode = node.leftChild;
				// Set left child of the node to the node's parent
				node.leftChild = parentNode;
				// Set the right child to what was originally the left
				parentNode.rightChild = childNode;
			} else {
				// Store right child of node
				childNode = node.rightChild;
				// Set right child of the node to the node's parent
				node.rightChild = parentNode;
				// Set the left child to what was originally the right
				parentNode.leftChild = childNode;
			}
			if (childNode != null) {
				childNode.parent = parentNode;
			}
			// Swap colors of node and its parent
			String parentColor = parentNode.color;
			parentNode.color = node.color;
			node.color = parentColor;
			// Swap node and its grandparent
			Node grandparentNode = parentNode.parent;
			parentNode.parent = node;
			node.parent = grandparentNode;
			if (grandparentNode == null) {
				root = node;
			} else if (grandparentNode.leftChild == parentNode) {
				grandparentNode.leftChild = node;
			} else {
				grandparentNode.rightChild = node;
			}
		}
	
		// Design choice: method made to print several different traversals to give the client a good description
		// Return a string representing the traversal of the tree
		public String traversal(Node node, int level, String order) {
			StringBuilder stringBuilder = new StringBuilder();
			if (node.value != -1) {
				if (order.equals("In-Order")) {
					stringBuilder.append(traversal(node.leftChild, level + 1, order));
					stringBuilder.append("(value: " + node.value + ", color: " + node.color + ", level: "
							+ level + ") ");
					stringBuilder.append(traversal(node.rightChild, level + 1, order));
				} else if (order.equals("Pre-Order")) {
					stringBuilder.append("(value: " + node.value + ", color: " + node.color + ", level: "
							+ level + ") ");
					stringBuilder.append(traversal(node.leftChild, level + 1, order));
					stringBuilder.append(traversal(node.rightChild, level + 1, order));
				} else if (order.equals("Post-Order")) {
					stringBuilder.append(traversal(node.leftChild, level + 1, order));
					stringBuilder.append(traversal(node.rightChild, level + 1, order));
					stringBuilder.append("(value: " + node.value + ", color: " + node.color + ", level: "
							+ level + ") ");
				}
			}
			return stringBuilder.toString();
		}
		
		// Print a string representing the tree in a certain traversal order.
		public String traversalString(String order) {
			StringBuilder stringBuilder = new StringBuilder();
			if (root == null) {
				stringBuilder.append("Empty tree");
			} else {
				stringBuilder.append(order + " Traversal: ");
				stringBuilder.append(traversal(root, 0, order));
			}
			return stringBuilder.toString();
		}
	
		// Design choice: method implemented recursively to search down the tree for the correct node.
		/* Search for a node with a certain value starting at a given node, going into the tree
		 * that the node is the root of if needed.
		 */
		public boolean search(Node node, int targetValue) {
			boolean found = false;
			// Node is null means value doesn't exist
			if (node != null) {
				/* Search the left or right subtrees if not matching target value, otherwise 
				 * value is found
				 */
				if (node.value < targetValue) {
					found = search(node.rightChild, targetValue);
				} else if (node.value > targetValue) {
					found = search(node.leftChild, targetValue);
				} else {
					found = true;
				}
			}
			return found;
		}
	
		// Main method
		public static void main(String[] args) {
			RedBlackTree tree = new RedBlackTree();

			tree.insert(50);
			tree.insert(37);
			tree.insert(18);
			tree.insert(62);
			tree.insert(69);
			tree.insert(12);
			tree.insert(31);
			tree.insert(87);
			tree.insert(82);
			tree.insert(25);
			tree.insert(75);
			System.out.println(tree.traversalString("In-Order"));
		}
}
