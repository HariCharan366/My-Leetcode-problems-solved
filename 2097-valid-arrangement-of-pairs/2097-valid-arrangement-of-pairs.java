import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int edgeCount = pairs.length;
        Map<Integer, ArrayDeque<Integer>> adjMap = new HashMap<>(edgeCount);
        Map<Integer, Integer> degDiff = new HashMap<>(edgeCount);

        for (int[] edge : pairs) {
            int from = edge[0];
            int to = edge[1];
            adjMap.computeIfAbsent(from, k -> new ArrayDeque<>()).addLast(to);
            degDiff.merge(from, 1, Integer::sum);
            degDiff.merge(to, -1, Integer::sum);
        }

        int entryNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> item : degDiff.entrySet()) {
            if (item.getValue() == 1) {
                entryNode = item.getKey();
                break;
            }
        }

        int[] callStack = new int[edgeCount + 1];
        int ptr = 0;
        callStack[ptr++] = entryNode;

        int[] trail = new int[edgeCount + 1];
        int writePos = edgeCount;

        while (ptr > 0) {
            int vertex = callStack[ptr - 1];
            ArrayDeque<Integer> outgoing = adjMap.get(vertex);
            if (outgoing != null && !outgoing.isEmpty()) {
                callStack[ptr++] = outgoing.pollLast();
            } else {
                trail[writePos--] = vertex;
                ptr--;
            }
        }

        int[][] ordered = new int[edgeCount][2];
        for (int idx = 0; idx < edgeCount; idx++) {
            ordered[idx][0] = trail[idx];
            ordered[idx][1] = trail[idx + 1];
        }

        return ordered;
    }
}