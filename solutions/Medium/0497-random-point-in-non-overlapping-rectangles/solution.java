// ──────────────────────────────────────────────────
// Problem  : 497. Random Point in Non-overlapping Rectangles
// Difficulty: Medium
// Tags     : Array, Math, Binary Search, Reservoir Sampling, Prefix Sum, Ordered Set, Randomized
// Link     : https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/
// Runtime  : 50 ms (beats 90%)
// Memory   : 52288000 (beats 41%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    int[][] rects;
    int[] prefix;
    int total;
    Random random;

    public Solution(int[][] rects) {
        this.rects = rects;
        this.prefix = new int[rects.length];
        this.random = new Random();

        for (int i = 0; i < rects.length; i++) {
            int points = (rects[i][2] - rects[i][0] + 1) *
                         (rects[i][3] - rects[i][1] + 1);

            total += points;
            prefix[i] = total;
        }
    }

    public int[] pick() {
        int randomValue = random.nextInt(total) + 1;

        int left = 0;
        int right = prefix.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefix[mid] < randomValue) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int[] rect = rects[left];

        int x = rect[0] + random.nextInt(rect[2] - rect[0] + 1);
        int y = rect[1] + random.nextInt(rect[3] - rect[1] + 1);

        return new int[]{x, y};
    }
}
