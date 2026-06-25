import java.util.Stack;

class Node{
	int val;
	Node left;
	Node right; 
	
	Node(int val){
		this.val = val;
		left = null;
		right = null;
	}
}
public class BSTIterator {
	
	Stack<Node> stack = new Stack<>();
	//push leftmost Nodes
	public BSTIterator(Node root){
		pushLeft(root);
	}
	private void pushLeft(Node root) {
		while(root!=null) {
			stack.push(root);
			root = root.left;
		}
		
	}
	
	public boolean hasNext() {
		return !stack.isEmpty();
	}
	
	 // Return next node (NOT value)
	public Node next() {
		Node curr = stack.pop();
		if(curr.right!=null) {
			pushLeft(curr.right);
		}
		return curr;
	}
	
	//TC:O(1)
	//SC:O(h) *height of tree = h
	
}
