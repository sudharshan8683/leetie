// ──────────────────────────────────────────────────
// Problem  : 1203. Sort Items by Groups Respecting Dependencies
// Difficulty: Hard
// Tags     : Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph
// Link     : https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
// Runtime  : 35 ms (beats 45%)
// Memory   : 78792000 (beats 8%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        List<Integer>[] groupGraph = new ArrayList[m + n];
        List<Integer>[] itemGraph = new ArrayList[n];

        int[] groupIndegree = new int[m + n];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < m + n; i++)
            groupGraph[i] = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();

            if (group[i] == -1)
                group[i] = m + i;
        }

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> items = topoSort(itemGraph, itemIndegree, n);

        List<Integer> groups = topoSort(groupGraph, groupIndegree, m + n);

        if (items.size() != n || groups.size() != m + n)
            return new int[0];

        List<Integer>[] map = new ArrayList[m + n];

        for (int i = 0; i < m + n; i++)
            map[i] = new ArrayList<>();

        for (int item : items)
            map[group[item]].add(item);

        List<Integer> ans = new ArrayList<>();

        for (int g : groups)
            ans.addAll(map[g]);

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            ans.add(u);

            for (int v : graph[u]) {
                indegree[v]--;

                if (indegree[v] == 0)
                    q.offer(v);
            }
        }

        return ans;
    }
}
