
//houses are arranged in form of a binary tree 
public class HouseRobber3 {
	public static int rob(TreeNode root) {
		int[] options = travel(root);
		return Math.max(options[0], options[1]);

	}

	private static int[] travel(TreeNode root) {
		if (root == null) {
			return new int[2];
		}
		int[] left_node_choices = travel(root.left);
		int[] right_node_choice = travel(root.right);
		int[] options = new int[2];
		options[0] = root.val + left_node_choices[1] + right_node_choice[1];
		options[1] = Math.max(left_node_choices[0], left_node_choices[1])
				+ Math.max(right_node_choice[0], right_node_choice[1]);
		return options;
	}

	public static void main(String[] args) {
		TreeNode root = new TreeNode(3);

		root.left = new TreeNode(2);
		root.right = new TreeNode(3);

		root.left.right = new TreeNode(3);
		root.right.right = new TreeNode(1);

		int result = rob(root);
		System.out.println(result);
	}
}

class TreeNode {
	int val;
	TreeNode left, right;

	TreeNode(int val) {
		this.val = val;
		this.left = null;
		this.right = null;
	}

	// TC: O(n)
	// SC: O(n)
}
