//3411. Maximum Subarray With Equal Products

public class MaxSubArrWEqualProducts {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int ans = 0;

        long productLimit = 1;
        int max = 0;

        for (int num : nums) {
            productLimit = lcm(productLimit, num);
            max = Math.max(max, num);
        }

        productLimit *= max;

        for (int i = 0; i < n; i++) {
            long product = 1;
            int gcd = 0;
            long lcm = 1;

            for (int j = i; j < n; j++) {
                product *= nums[j];

                gcd = findGCD(gcd, nums[j]);
                lcm = lcm(lcm, nums[j]);

                if (product > productLimit) {
                    break;
                }

                if (product == gcd * lcm) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }

        return ans;
    }

    private int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    private long lcm(long a, long b) {
        return (a / findGCD((int) a, (int) b)) * b;
    }
}
