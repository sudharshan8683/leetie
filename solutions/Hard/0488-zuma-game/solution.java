// ──────────────────────────────────────────────────
// Problem  : 488. Zuma Game
// Difficulty: Hard
// Tags     : String, Dynamic Programming, Stack, Breadth-First Search, Memoization
// Link     : https://leetcode.com/problems/zuma-game/
// Runtime  : 240 ms (beats 72%)
// Memory   : 57500000 (beats 33%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    private static final int INF = 1000000;
    private Map<String, Integer> memo = new HashMap<>();

    public int findMinStep(String board, String hand) {
        // sort hand so same colours are together (helps skip duplicates + memo key)
        char[] h = hand.toCharArray();
        Arrays.sort(h);
        int ans = dfs(board, new String(h));
        return ans >= INF ? -1 : ans;
    }

    private int dfs(String board, String hand) {
        if (board.isEmpty()) return 0;          // all cleared
        if (hand.isEmpty()) return INF;         // no balls left, board not empty

        String key = board + "#" + hand;
        if (memo.containsKey(key)) return memo.get(key);

        int best = INF;
        int n = board.length();

        for (int i = 0; i <= n; i++) {                  // insert position
            for (int j = 0; j < hand.length(); j++) {   // which ball from hand
                // 1) same colour ball tried already at this position
                if (j > 0 && hand.charAt(j) == hand.charAt(j - 1)) continue;

                // 2) inserting same colour just after the same colour
                //    gives same result as inserting before it -> skip
                if (i > 0 && board.charAt(i - 1) == hand.charAt(j)) continue;

                boolean worth = false;

                // case A: ball colour == board[i]  (extend a group)
                if (i < n && board.charAt(i) == hand.charAt(j)) worth = true;

                // case B: board[i-1] == board[i] and ball is a DIFFERENT colour
                //         (put ball in between a pair - only useful if
                //          it later helps to form a triple)
                if (i > 0 && i < n
                        && board.charAt(i - 1) == board.charAt(i)
                        && board.charAt(i) != hand.charAt(j)) worth = true;

                if (!worth) continue;

                String newBoard = clean(board.substring(0, i) + hand.charAt(j) + board.substring(i));
                String newHand = hand.substring(0, j) + hand.substring(j + 1);

                best = Math.min(best, dfs(newBoard, newHand) + 1);
            }
        }

        memo.put(key, best);
        return best;
    }

    // keep removing groups of 3+ same colour until none left
    private String clean(String s) {
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
            if (j - i >= 3) {
                return clean(s.substring(0, i) + s.substring(j));
            }
            i = j;
        }
        return s;
    }
}