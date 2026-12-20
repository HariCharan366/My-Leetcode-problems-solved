class Solution {
    public long subArrayRanges(int[] nums) {
        return aggregateBounds(nums, true) - aggregateBounds(nums, false);
    }

    private long aggregateBounds(int[] data, boolean takeUpper) {
        int len = data.length;
        int[] monoStack = new int[len];
        int ptr = -1;
        long acc = 0;

        for (int right = 0; right <= len; right++) {
            while (ptr >= 0 && (right == len || (takeUpper ? data[monoStack[ptr]] <= data[right] : data[monoStack[ptr]] >= data[right]))) {
                int pivot = monoStack[ptr--];
                int left = ptr < 0 ? -1 : monoStack[ptr];
                long spanCount = (long) (pivot - left) * (right - pivot);
                acc += spanCount * data[pivot];
            }
            if (right < len) {
                monoStack[++ptr] = right;
            }
        }
        return acc;
    }
}