// ──────────────────────────────────────────────────
// Problem  : 475. Heaters
// Difficulty: Medium
// Tags     : Array, Two Pointers, Binary Search, Sorting
// Link     : https://leetcode.com/problems/heaters/
// Runtime  : 20 ms (beats 51%)
// Memory   : 47436000 (beats 56%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);

        int radius = 0;

        for (int house : houses) {
            int index = Arrays.binarySearch(heaters, house);

            if (index >= 0) continue;

            index = -index - 1;

            int right = index < heaters.length
                    ? heaters[index] - house : Integer.MAX_VALUE;

            int left = index > 0
                    ? house - heaters[index - 1] : Integer.MAX_VALUE;

            radius = Math.max(radius, Math.min(left, right));
        }

        return radius;
    }
}
