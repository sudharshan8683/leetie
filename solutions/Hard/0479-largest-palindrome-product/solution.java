// ──────────────────────────────────────────────────
// Problem  : 479. Largest Palindrome Product
// Difficulty: Hard
// Tags     : Math, Enumeration
// Link     : https://leetcode.com/problems/largest-palindrome-product/
// Runtime  : 78 ms (beats 74%)
// Memory   : 45572000 (beats 14%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) return 9;

        long max = (long) Math.pow(10, n) - 1;
        long min = (long) Math.pow(10, n - 1);

        for (long left = max; left >= min; left--) {
            String s = Long.toString(left);
            long palindrome = Long.parseLong(
                    s + new StringBuilder(s).reverse().toString()
            );

            for (long x = max; x * x >= palindrome; x--) {
                if (palindrome % x == 0) {
                    long y = palindrome / x;

                    if (y >= min && y <= max) {
                        return (int) (palindrome % 1337);
                    }
                }
            }
        }

        return 0;
    }
}

