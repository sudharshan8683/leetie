// ──────────────────────────────────────────────────
// Problem  : 482. License Key Formatting
// Difficulty: Easy
// Tags     : String
// Link     : https://leetcode.com/problems/license-key-formatting/
// Runtime  : 10 ms (beats 93%)
// Memory   : 45808000 (beats 66%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);

            if (c == '-') continue;

            if (count == k) {
                sb.append('-');
                count = 0;
            }

            sb.append(Character.toUpperCase(c));
            count++;
        }

        return sb.reverse().toString();
    }
}
