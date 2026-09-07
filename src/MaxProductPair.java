public class MaxProductPair {

    public static void maxProductPair(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array should have at least two elements.");
            return;
        }

        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int num : arr) {

            // Find two largest
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }

            // Find two smallest
            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }
        }

        long product1 = 1L * max1 * max2;
        long product2 = 1L * min1 * min2;

        if (product1 >= product2) {
            System.out.println("Pair: " + max2 + ", " + max1);
            System.out.println("Maximum Product: " + product1);
        } else {
            System.out.println("Pair: " + min1 + ", " + min2);
            System.out.println("Maximum Product: " + product2);
        }
    }

    public static void main(String[] args) {
        int[] arr = {-10, -3, 5, 6, -2};

        maxProductPair(arr);
    }
}