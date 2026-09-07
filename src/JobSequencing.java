import java.util.Arrays;

//delay the jobs to the end days
//max profit job

public class JobSequencing {
	static void jobSequencing(Jobs[] jobs) {
		Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
		int maxDeadline = 0;
		for (Jobs job : jobs) {
			maxDeadline = Math.max(maxDeadline, job.deadline);
		}
		int[] slot = new int[maxDeadline + 1];
		Arrays.fill(slot, -1);
		int totalProfit = 0;
		int countDays = 0;
		for (Jobs job : jobs) {
			for (int j = job.deadline; j >= 1; j--) {
				if (slot[j] == -1) {
					slot[j] = job.id;
					totalProfit += job.profit;
					countDays++;
					break;
				}
			}
		}
		System.out.println("Jobs Done : " + countDays);
		System.out.println("Total Profit : " + totalProfit);
		System.out.println("Print Jobs");
		for (int i = 1; i <= maxDeadline; i++) {
			if (slot[i] != -1) {
				System.out.println("Print Jobs in sequence " + slot[i]);
			}
		}

	}

	public static void main(String[] args) {

		Jobs[] jobs = { new Jobs(1, 4, 20), new Jobs(2, 1, 10), new Jobs(3, 1, 40), new Jobs(4, 1, 30) };

		jobSequencing(jobs);
	}

}

class Jobs {
	int id;
	int deadline;
	int profit;

	Jobs(int id, int deadline, int profit) {
		this.id = id;
		this.deadline = deadline;
		this.profit = profit;

	}

}
//TC: O(nlogn + n*maxDeadline)
//SC:O(maxDeadline)
