import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class RottenOranges {

	public int orangesRotting(int[][] grid) {
		if (grid == null || grid.length == 0) {
			return -1;
		}
		int rows = grid.length;
		int cols = grid[0].length;
		int[][] time = new int[rows][cols];
		for (int i = 0; i < rows; i++) {
			Arrays.fill(time[i], Integer.MAX_VALUE);
		}

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				if (grid[i][j] == 2) {
					dfs(grid, time, i, j, 0);
				}
			}
		}

		int timeRequired = 0;
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				if (grid[i][j] == 1) {
					if (time[i][j] == Integer.MAX_VALUE)
						return -1;

					timeRequired = Math.max(timeRequired, time[i][j]);
				}
			}
		}
		return timeRequired;

	}

	private void dfs(int[][] grid, int[][] time, int i, int j, int currentTime) {
		if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == 0 || currentTime >= time[i][j]) {
			return;
		}
		time[i][j] = currentTime;
		dfs(grid, time, i - 1, j, currentTime + 1);
		dfs(grid, time, i + 1, j, currentTime + 1);
		dfs(grid, time, i, j - 1, currentTime + 1);
		dfs(grid, time, i, j + 1, currentTime + 1);

	}
}

//

class BFSRottenOranges {
	public int orangesRotting(int[][] grid) {
		if (grid == null || grid.length == 0) {
			return -1;
		}
		int rows = grid.length;
		int cols = grid[0].length;
		Queue<int[]> queue = new LinkedList<>();
		int count_fresh = 0;
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				if (grid[i][j] == 2) {
					queue.offer(new int[] { i, j });
				}
				if (grid[i][j] !=0 ) {
					count_fresh++;
				}
			}
		}
		if (count_fresh == 0)
			return 0;
		int count_min = 0, cnt = 0;
		int[] dx = { 0, 0, 1, -1 };
		int[] dy = { 1, -1, 0, 0 };
		while (!queue.isEmpty()) {
			int size = queue.size();
			cnt+=size;
			for (int i = 0; i < size; i++) {
				int[] point = queue.poll();
				for (int j = 0; j < 4; j++) {
					int x = point[0] + dx[j];
					int y = point[1] + dy[j];
					if (x < 0 || x >= rows || y < 0 || y >= cols || grid[x][y] == 0 || grid[x][y] == 2)
						continue;
					grid[x][y] = 2;
					queue.offer(new int[] { x, y });
					
				}
			}
			if (queue.size() != 0) {
				count_min++;
			}

		}
		return count_fresh == cnt ? count_min : -1;

	}
}

//TC: O(NXN)X4
//SC:O(NXN)
