// ──────────────────────────────────────────────────
// Problem  : 481. Magical String
// Difficulty: Medium
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/magical-string/
// Runtime  : 4 ms (beats 85%)
// Memory   : 43324000 (beats 83%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public int magicalString(int n) {
        if (n <= 3) return 1;

        int[] s = new int[n];
        s[0] = 1;
        s[1] = 2;
        s[2] = 2;

        int head = 2, tail = 3, num = 1;
        int count = 1;

        while (tail < n) {
            int repeat = s[head++];

            for (int i = 0; i < repeat && tail < n; i++) {
                s[tail++] = num;

                if (num == 1) count++;
            }

            num = 3 - num;
        }

        return count;
    }
}
