//3946. Maximum Number of Items From Sale I

public class MaxNoOfItemsForSale1 {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] dp = new int[budget + 1];

        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            minPrice = Math.min(minPrice, price);

            int count = 0;

            for (int j = 0; j < n; j++) {
                if (items[j][0] % factor == 0) {
                    count++;
                }
            }

            for (int j = budget; j >= price; j--) {
                dp[j] = Math.max(
                    dp[j],
                    dp[j - price] + count
                );
            }
        }

        int ans = 0;

        for (int j = 0; j <= budget; j++) {
            ans = Math.max(
                ans,
                dp[j] + (budget - j) / minPrice
            );
        }

        return ans;
    }
}
