import java.util.LinkedList;
import java.util.Queue;

//Graph
//DFS
public class NumberOfProvince {
	public int findCircleNum(int[][] isConnected) {
		int n = isConnected.length;
		boolean[] visited = new boolean[n];
		int province = 0;
		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				dfs(isConnected, visited, i);
				province++;
			}
		}
		return province;

	}

	public void dfs(int[][] isConnected, boolean[] visited, int city) {
		visited[city] = true;
		for (int neighbour = 0; neighbour < isConnected.length; neighbour++) {
			if (neighbour != city && isConnected[city][neighbour] == 1 && !visited[neighbour]) {
				dfs(isConnected, visited, neighbour);
			}

		}
	}
}

// BFS

class BFSSolution {
	public int findCircleNum(int[][] isConnected) {
		int n = isConnected.length;
		boolean[] visited = new boolean[n];
		int province = 0;
		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				queue.offer(i);
				visited[i] = true;

				while (!queue.isEmpty()) {
					int city = queue.poll();
					for (int j = 0; j < n; j++) {
						if (isConnected[city][j] == 1 && !visited[j]) {
							queue.offer(j);
							visited[j] = true;
						}
					}
				}
				province++;
			}
		}
		return province;
	}
}


//TC: O(n^2)
//SC:O(n)