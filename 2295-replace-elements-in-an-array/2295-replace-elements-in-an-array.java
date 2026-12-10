class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int peak = 0;
        for (int item : nums) {
            if (item > peak) {
                peak = item;
            }
        }
        for (int[] step : operations) {
            if (step[1] > peak) {
                peak = step[1];
            }
        }
        int[] slotTable = new int[peak + 1];
        for (int cursor = 0; cursor < nums.length; cursor++) {
            slotTable[nums[cursor]] = cursor;
        }
        for (int[] step : operations) {
            int location = slotTable[step[0]];
            nums[location] = step[1];
            slotTable[step[1]] = location;
        }
        return nums;
    }
}