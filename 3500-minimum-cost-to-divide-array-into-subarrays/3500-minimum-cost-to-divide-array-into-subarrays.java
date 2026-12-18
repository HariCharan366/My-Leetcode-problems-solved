class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int count = nums.length;
        long[] sumValues = new long[count];
        sumValues[0] = nums[0];
        for (int pos = 1; pos < count; pos++) {
            sumValues[pos] = sumValues[pos - 1] + nums[pos];
        }

        long[] tailWeights = new long[count + 1];
        for (int pos = count - 1; pos >= 0; pos--) {
            tailWeights[pos] = tailWeights[pos + 1] + cost[pos];
        }

        long[] memo = new long[count + 1];
        long factor = k;

        for (int start = count - 1; start >= 0; start--) {
            long startWeight = tailWeights[start];
            long lowest = Long.MAX_VALUE;
            for (int finish = start; finish < count; finish++) {
                long candidate = sumValues[finish] * (startWeight - tailWeights[finish + 1]) + memo[finish + 1];
                if (candidate < lowest) {
                    lowest = candidate;
                }
            }
            memo[start] = lowest + factor * startWeight;
        }

        return memo[0];
    }
}