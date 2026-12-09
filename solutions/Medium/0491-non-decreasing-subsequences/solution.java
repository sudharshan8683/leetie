// ──────────────────────────────────────────────────
// Problem  : 491. Non-decreasing Subsequences
// Difficulty: Medium
// Tags     : Array, Hash Table, Backtracking, Bit Manipulation
// Link     : https://leetcode.com/problems/non-decreasing-subsequences/
// Runtime  : 8 ms (beats 60%)
// Memory   : 52212000 (beats 72%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    private List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> findSubsequences(int[] nums) {
        dfs(nums, 0, new ArrayList<>());
        return res;
    }

    private void dfs(int[] nums, int start, List<Integer> path) {
        // every path with 2+ elements is a valid answer
        if (path.size() >= 2) {
            res.add(new ArrayList<>(path));
        }

        // used = values already tried at THIS level (to avoid duplicates)
        Set<Integer> used = new HashSet<>();

        for (int i = start; i < nums.length; i++) {
            // must be non-decreasing
            if (!path.isEmpty() && nums[i] < path.get(path.size() - 1)) continue;

            // same value already tried at this level -> skip
            if (!used.add(nums[i])) continue;

            path.add(nums[i]);           // choose
            dfs(nums, i + 1, path);      // explore
            path.remove(path.size() - 1); // un-choose (backtrack)
        }
    }
}