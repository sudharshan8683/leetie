// ──────────────────────────────────────────────────
// Problem  : 483. Smallest Good Base
// Difficulty: Hard
// Tags     : Math, Binary Search
// Link     : https://leetcode.com/problems/smallest-good-base/
// Runtime  : 5 ms (beats 41%)
// Memory   : 41892000 (beats 97%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);

        for (int m = 63; m >= 2; m--) {
            long low = 2;
            long high = (long) Math.pow(num, 1.0 / (m - 1)) + 1;

            while (low <= high) {
                long base = low + (high - low) / 2;
                long sum = 1;
                long value = 1;

                for (int i = 1; i < m; i++) {
                    if (value > num / base) {
                        sum = num + 1;
                        break;
                    }

                    value *= base;

                    if (sum > num - value) {
                        sum = num + 1;
                        break;
                    }

                    sum += value;
                }

                if (sum == num) {
                    return Long.toString(base);
                } else if (sum < num) {
                    low = base + 1;
                } else {
                    high = base - 1;
                }
            }
        }

        return Long.toString(num - 1);
    }
}
