
public class LowestCommonAncestorInBinaryTree {
	public static void main(String[] args) {
        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        // p = 5
        TreeNode p = root.left;

        // q = 1
        TreeNode q = root.right;

        TreeNode lca = lowestCommonAncestor(root, p, q);

        System.out.println("LCA = " + lca.val);

	}

	private static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
		if (root == null || root == p || root == q) {
			return root;
		}
		TreeNode left = lowestCommonAncestor(root.left, p, q);
		TreeNode right = lowestCommonAncestor(root.right, p, q);
		if (left == null) {
			return right;
		} else if (right == null) {
			return left;
		} else {
			return root;
		}

	}

}

//Time Complexity
//O(N) - Every node is visited at most once.
//Space Complexity
//O(H) - Recursive stack space.
