class Solution {
    public int longestSubarray(int[] nums) {
        int count = nums.length;
        if (count <= 2) {
            return count;
        }

        int[] rightSpan = new int[count];
        rightSpan[count - 1] = 1;
        for (int idx = count - 2; idx >= 0; idx--) {
            rightSpan[idx] = (nums[idx] <= nums[idx + 1]) ? rightSpan[idx + 1] + 1 : 1;
        }

        int maxSpan = 1 + rightSpan[1];
        int leftSpan = 1;

        for (int pivot = 1; pivot < count - 1; pivot++) {
            int candidate;
            if (nums[pivot - 1] <= nums[pivot + 1]) {
                candidate = leftSpan + 1 + rightSpan[pivot + 1];
            } else {
                candidate = (leftSpan > rightSpan[pivot + 1] ? leftSpan : rightSpan[pivot + 1]) + 1;
            }
            if (candidate > maxSpan) {
                maxSpan = candidate;
            }
            leftSpan = (nums[pivot] >= nums[pivot - 1]) ? leftSpan + 1 : 1;
        }

        if (leftSpan + 1 > maxSpan) {
            maxSpan = leftSpan + 1;
        }

        return maxSpan;
    }
}