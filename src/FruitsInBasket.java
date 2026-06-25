import java.util.HashMap;
import java.util.Map;

//Find the length of the longest contiguous subarray with atmost 2 distinct integers
public class FruitsInBasket {
	public static int totalFruit(int[] fruits) {
		Map<Integer, Integer> basket = new HashMap<>();
		int left = 0;
		int right = 0;
		int maxFruits = 0;
		for (right = 0; right < fruits.length; right++) {
			int currentCount = basket.getOrDefault(fruits[right], 0);
			basket.put(fruits[right], currentCount + 1);

			while (basket.size() > 2) {
				int fruitCount = basket.get(fruits[left]);
				if (fruitCount == 1) {
					basket.remove(fruits[left]);
				} else {
					basket.put(fruits[left], fruitCount - 1);
				}
				left++;
			}
			maxFruits = Math.max(maxFruits, right - left + 1);
		}
		return maxFruits;
	}

	public static void main(String[] args) {
		int[] fruits = { 1, 2, 3, 2, 2 };
		int result = totalFruit(fruits);
		System.out.print(result);

	}
	
	//TC:O(n)
	//SC:O(1)//Because map size ≤ 3 (at most)
}
