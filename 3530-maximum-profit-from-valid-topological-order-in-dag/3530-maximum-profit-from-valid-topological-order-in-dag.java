import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            int[] sortedScores = Arrays.copyOf(score, n);
            Arrays.sort(sortedScores);
            int total = 0;
            for (int k = 0; k < n; k++) {
                total += (k + 1) * sortedScores[k];
            }
            return total;
        }

        int[] reqMask = new int[n];
        for (int[] link : edges) {
            reqMask[link[1]] |= (1 << link[0]);
        }

        int limit = 1 << n;
        int[] memo = new int[limit];
        Arrays.fill(memo, -1);
        memo[0] = 0;

        for (int state = 0; state < limit; state++) {
            int baseVal = memo[state];
            if (baseVal < 0) {
                continue;
            }
            int weight = Integer.bitCount(state) + 1;
            for (int idx = 0; idx < n; idx++) {
                int flag = 1 << idx;
                if ((state & flag) == 0 && (state & reqMask[idx]) == reqMask[idx]) {
                    int nextState = state | flag;
                    int candidate = baseVal + weight * score[idx];
                    if (candidate > memo[nextState]) {
                        memo[nextState] = candidate;
                    }
                }
            }
        }

        return memo[limit - 1];
    }
}