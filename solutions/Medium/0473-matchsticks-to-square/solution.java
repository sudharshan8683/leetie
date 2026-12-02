// ──────────────────────────────────────────────────
// Problem  : 473. Matchsticks to Square
// Difficulty: Medium
// Tags     : Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask
// Link     : https://leetcode.com/problems/matchsticks-to-square/
// Runtime  : 8 ms (beats 64%)
// Memory   : 42776000 (beats 61%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    int target;
    int[] sides;

    public boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for (int x : matchsticks) {
            sum += x;
        }

        if (sum % 4 != 0) {
            return false;
        }

        target = sum / 4;

        Arrays.sort(matchsticks);

        if (matchsticks[matchsticks.length - 1] > target) {
            return false;
        }

        sides = new int[4];

        return solve(matchsticks, matchsticks.length - 1);
    }

    boolean solve(int[] a, int index) {
        if (index < 0) {
            return true;
        }

        int stick = a[index];

        for (int i = 0; i < 4; i++) {
            if (sides[i] + stick <= target) {
                sides[i] += stick;

                if (solve(a, index - 1)) {
                    return true;
                }

                sides[i] -= stick;
            }

            if (sides[i] == 0) {
                break;
            }
        }

        return false;
    }
}
