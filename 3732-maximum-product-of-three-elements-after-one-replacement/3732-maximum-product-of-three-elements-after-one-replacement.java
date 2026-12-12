class Solution {
    public long maxProduct(int[] nums) {
        long topMag = 0;
        long runnerUpMag = 0;

        for (int entry : nums) {
            long absVal = entry < 0 ? -(long) entry : (long) entry;
            if (absVal >= topMag) {
                runnerUpMag = topMag;
                topMag = absVal;
            } else if (absVal > runnerUpMag) {
                runnerUpMag = absVal;
            }
        }

        return topMag * runnerUpMag * 100000L;
    }
}