class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int len = nums.length;
        long[] valPrefix = new long[len + 1];
        long[] wtPrefix = new long[len + 1];
        for (int idx = 0; idx < len; idx++) {
            valPrefix[idx + 1] = valPrefix[idx] + nums[idx];
            wtPrefix[idx + 1] = wtPrefix[idx] + cost[idx];
        }

        long[] minTotal = new long[len + 1];
        int[] hull = new int[len + 1];
        int head = 0;
        int tail = 0;
        hull[tail++] = 0;

        long shiftBase = (long) k * wtPrefix[len];

        for (int end = 1; end <= len; end++) {
            long queryX = valPrefix[end] + k;
            while (tail - head >= 2) {
                int first = hull[head];
                int second = hull[head + 1];
                if ((wtPrefix[second] - wtPrefix[first]) * queryX >= minTotal[second] - minTotal[first]) {
                    head++;
                } else {
                    break;
                }
            }

            int bestCut = hull[head];
            minTotal[end] = valPrefix[end] * wtPrefix[end] + shiftBase + minTotal[bestCut] - wtPrefix[bestCut] * queryX;

            while (tail - head >= 2) {
                int p1 = hull[tail - 2];
                int p2 = hull[tail - 1];
                long lhs = (minTotal[end] - minTotal[p2]) * (wtPrefix[p2] - wtPrefix[p1]);
                long rhs = (minTotal[p2] - minTotal[p1]) * (wtPrefix[end] - wtPrefix[p2]);
                if (lhs <= rhs) {
                    tail--;
                } else {
                    break;
                }
            }
            hull[tail++] = end;
        }

        return minTotal[len];
    }
}