// ──────────────────────────────────────────────────
// Problem  : 476. Number Complement
// Difficulty: Easy
// Tags     : Bit Manipulation
// Link     : https://leetcode.com/problems/number-complement/
// Runtime  : 0 ms (beats 100%)
// Memory   : 41864000 (beats 40%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public int findComplement(int num) {
        int mask = 0;

        while (mask < num) {
            mask = (mask << 1) | 1;
        }

        return mask ^ num;
    }
}
