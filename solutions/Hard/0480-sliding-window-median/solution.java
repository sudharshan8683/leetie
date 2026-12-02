// ──────────────────────────────────────────────────
// Problem  : 480. Sliding Window Median
// Difficulty: Hard
// Tags     : Array, Hash Table, Sliding Window, Heap (Priority Queue), Treap
// Link     : https://leetcode.com/problems/sliding-window-median/
// Runtime  : 131 ms (beats 15%)
// Memory   : 66100000 (beats 58%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    TreeMap<Integer, Integer> left = new TreeMap<>();
    TreeMap<Integer, Integer> right = new TreeMap<>();
    int leftSize = 0, rightSize = 0;

    void add(TreeMap<Integer, Integer> map, int x) {
        map.put(x, map.getOrDefault(x, 0) + 1);
    }

    void remove(TreeMap<Integer, Integer> map, int x) {
        int count = map.get(x);

        if (count == 1) map.remove(x);
        else map.put(x, count - 1);
    }

    void insert(int x) {
        if (left.isEmpty() || x <= left.lastKey()) {
            add(left, x);
            leftSize++;
        } else {
            add(right, x);
            rightSize++;
        }

        balance();
    }

    void erase(int x) {
        if (left.containsKey(x)) {
            remove(left, x);
            leftSize--;
        } else {
            remove(right, x);
            rightSize--;
        }

        balance();
    }

    void balance() {
        while (leftSize > rightSize + 1) {
            int x = left.lastKey();
            remove(left, x);
            leftSize--;
            add(right, x);
            rightSize++;
        }

        while (leftSize < rightSize) {
            int x = right.firstKey();
            remove(right, x);
            rightSize--;
            add(left, x);
            leftSize++;
        }
    }

    double median() {
        if (leftSize > rightSize) {
            return left.lastKey();
        }

        return ((long) left.lastKey() + right.firstKey()) / 2.0;
    }

    public double[] medianSlidingWindow(int[] nums, int k) {
        double[] ans = new double[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            insert(nums[i]);

            if (i >= k) {
                erase(nums[i - k]);
            }

            if (i >= k - 1) {
                ans[i - k + 1] = median();
            }
        }

        return ans;
    }
}
