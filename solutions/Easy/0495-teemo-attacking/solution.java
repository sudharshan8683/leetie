// ──────────────────────────────────────────────────
// Problem  : 495. Teemo Attacking
// Difficulty: Easy
// Tags     : Array, Simulation
// Link     : https://leetcode.com/problems/teemo-attacking/
// Runtime  : 3 ms (beats 94%)
// Memory   : 47848000 (beats 41%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;

        for (int i = 0; i < timeSeries.length - 1; i++) {
            total += Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
        }

        if (timeSeries.length > 0) {
            total += duration;
        }

        return total;
    }
}
