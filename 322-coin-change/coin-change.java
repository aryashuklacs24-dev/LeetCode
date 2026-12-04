import java.util.*;

class Solution {

    int[][] dp;

    int fun(int i, int amount, int[] coins) {

        if (i == coins.length) {
            if (amount == 0) return 0;
            return 100000;
        }

        if (dp[i][amount] != -1)
            return dp[i][amount];

        int notPick = fun(i + 1, amount, coins);
        int pick = 100000;

        if (coins[i] <= amount) {
            pick = 1 + fun(i, amount - coins[i], coins);
        }

        return dp[i][amount] = Math.min(pick, notPick);
    }

    public int coinChange(int[] coins, int amount) {

        dp = new int[coins.length][amount + 1];

        for (int i = 0; i < coins.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        int ans = fun(0, amount, coins);

        return ans >= 100000 ? -1 : ans;
    }
}