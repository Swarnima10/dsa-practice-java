
public class DiameterOfBinaryTree {
	static int diameter = 0;

	public static void main(String[] args) {
		TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println(diameterOfBinaryTree(root)); 

	}

	public static int diameterOfBinaryTree(TreeNode root) {
		diameter = 0;
		height(root);
		return diameter;
	}

	private static int height(TreeNode root) {
		if (root == null) {
			return 0;
		}
		int leftHeight = height(root.left);
		int rightHeight = height(root.right);
		diameter = Math.max(diameter, leftHeight + rightHeight);
		return 1 + Math.max(leftHeight, rightHeight);
	}
}

//Time: O(N) (each node is visited once)
//Space: O(H) (recursion stack)
//Balanced tree: O(log N)
//Skewed tree: O(N)
