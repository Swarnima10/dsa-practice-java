class MaximumPathSum {
    int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxPathDown(root);
        return max;
    }

    private int maxPathDown(TreeNode root) {
        if (root == null) return 0;

        int left = Math.max(0, maxPathDown(root.left));
        int right = Math.max(0, maxPathDown(root.right));

        max = Math.max(max, left + right + root.val);

        return Math.max(left, right) + root.val;
    }
}

//TC:O(n)
//SC:O(n)