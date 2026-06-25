//mXn grid start is top left , the endpoint is bottom right, you can only go down or right one step.Find teh total number of ways you can reach start to end
public class UniquePaths {
	public static int uniquePaths(int m, int n) {
		int[][] grid = new int[m][n];
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (i == 0 || j == 0) {
					grid[i][j] = 1;
				} else {
					grid[i][j] = grid[i - 1][j] + grid[i][j - 1];
				}
			}
		}
		return grid[m - 1][n - 1];
	}

	public static void main(String[] args) {
		int result = uniquePaths(2, 3);
		System.out.print(result);
	}

	// TC:O(m x n)
	// SC:O(m x n )

}