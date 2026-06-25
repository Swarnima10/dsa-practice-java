import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SecondHighestSalary {
	public static double findSecondHighest(List<Employee> employees) {
		return employees.stream().mapToDouble(Employee::getSalary).distinct().boxed().sorted(Comparator.reverseOrder())
				.skip(1).findFirst().orElseThrow(() -> new RuntimeException("Less than 2 unique salaries"));
	}

	// ── Approach 2: TreeSet (naturally sorted, no duplicates) ─
	public static double findSecondHighestTreeSet(List<Employee> employees) {
		TreeSet<Double> salaries = employees.stream().map(Employee::getSalary)
				.collect(Collectors.toCollection(TreeSet::new));
		salaries.pollLast();
		return salaries.last();

	}

	// ── Find employees ranked Nth to Mth by salary ─────────
	public static List<Employee> rankedSalaries(List<Employee> emps, int from, int to) {
		return emps.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).distinct()
				.skip(from - 1) // skip first (from-1) elements
				.limit(to - from + 1) // take 'to-from+1' elements
				.collect(Collectors.toList());
	}

	public static void main(String[] args) {
		List<Employee> emps = Arrays.asList(new Employee("Alice", 90000), new Employee("Bob", 95000),
				new Employee("Carol", 85000), new Employee("Dave", 90000), new Employee("Eve", 78000));
		System.out.println("2nd highest: " + findSecondHighest(emps)); // 90000.0
		System.out.println("Ranked 2-3: " + rankedSalaries(emps, 2, 3)); // [Alice/Dave, Carol]
	}
	
	/*-- 2nd highest salary (handles ties with DENSE_RANK)
	SELECT name, salary
	FROM (
	    SELECT name, salary,
	           DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
	    FROM employees
	) ranked
	WHERE rnk = 2;
	 
	-- Employees with 10th to 15th highest salary
	SELECT name, salary, rnk
	FROM (
	    SELECT name, salary,
	           DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
	    FROM employees
	) ranked
	WHERE rnk BETWEEN 10 AND 15
	ORDER BY rnk;*/

	
	//TC:O(nlogn)
}
