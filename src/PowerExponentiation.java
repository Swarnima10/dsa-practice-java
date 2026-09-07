public class PowerExponentiation {

    public static double pow(double x, int n) {

        double ans = 1;
        long m = n;

        if (m < 0) {
            m = -m;
        }

        while (m > 0) {
            if (m % 2 == 1) {
                ans = ans * x;
                m = m - 1;
            } else {
                m = m / 2;
                x = x * x;
            }
        }

        if (n < 0) {
            ans = 1 / ans;
        }

        return ans;
    }
}

//TC:O(logbase2 n)
//SC:O(1)