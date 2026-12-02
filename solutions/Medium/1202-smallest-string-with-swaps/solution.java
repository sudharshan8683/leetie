// ──────────────────────────────────────────────────
// Problem  : 1202. Smallest String With Swaps
// Difficulty: Medium
// Tags     : Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find, Sorting
// Link     : https://leetcode.com/problems/smallest-string-with-swaps/
// Runtime  : 43 ms (beats 71%)
// Memory   : 84356000 (beats 98%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;
class Solution {
    int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.computeIfAbsent(root, k -> new PriorityQueue<>())
               .offer(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }
}
