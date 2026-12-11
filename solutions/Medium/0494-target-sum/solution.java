// ──────────────────────────────────────────────────
// Problem  : 494. Target Sum
// Difficulty: Medium
// Tags     : Array, Dynamic Programming, Backtracking, Knapsack Problem, 0-1 Knapsack
// Link     : https://leetcode.com/problems/target-sum/
// Runtime  : 8 ms (beats 64%)
// Memory   : 46476000 (beats 18%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (Math.abs(target) > sum) {
            return 0;
        }

        int[][] dp = new int[nums.length + 1][2 * sum + 1];

        dp[0][sum] = 1;

        for (int i = 1; i <= nums.length; i++) {
            for (int j = 0; j <= 2 * sum; j++) {
                if (dp[i - 1][j] > 0) {
                    int num = nums[i - 1];

                    if (j + num <= 2 * sum) {
                        dp[i][j + num] += dp[i - 1][j];
                    }

                    if (j - num >= 0) {
                        dp[i][j - num] += dp[i - 1][j];
                    }
                }
            }
        }

        return dp[nums.length][sum + target];
    }
}
