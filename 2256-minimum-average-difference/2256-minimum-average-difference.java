class Solution {
    public int minimumAverageDifference(int[] nums) {
        int size = nums.length;
        long totalSum = 0;
        for (int val : nums) {
            totalSum += val;
        }
        long leftSum = 0;
        long smallestDiff = Long.MAX_VALUE;
        int bestIdx = 0;
        for (int idx = 0; idx < size; idx++) {
            leftSum += nums[idx];
            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (idx + 1);
            long rightAvg = (idx == size - 1) ? 0 : rightSum / (size - idx - 1);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < smallestDiff) {
                smallestDiff = diff;
                bestIdx = idx;
                if (smallestDiff == 0) {
                    return bestIdx;
                }
            }
        }
        return bestIdx;
    }
}