class Solution {
    public int longestArithmetic(int[] nums) {
        int total = nums.length;
        if (total <= 3) {
            return total;
        }

        int[] suffixRun = new int[total];
        suffixRun[total - 1] = 1;
        suffixRun[total - 2] = 2;
        for (int pos = total - 3; pos >= 0; pos--) {
            if (nums[pos + 1] - nums[pos] == nums[pos + 2] - nums[pos + 1]) {
                suffixRun[pos] = suffixRun[pos + 1] + 1;
            } else {
                suffixRun[pos] = 2;
            }
        }

        int best = 1 + suffixRun[1];
        int prefixRun = 1;

        for (int pivot = 1; pivot < total - 1; pivot++) {
            if (prefixRun + 1 > best) {
                best = prefixRun + 1;
            }
            if (suffixRun[pivot + 1] + 1 > best) {
                best = suffixRun[pivot + 1] + 1;
            }

            int spanDiff = nums[pivot + 1] - nums[pivot - 1];
            if ((spanDiff & 1) == 0) {
                int stride = spanDiff / 2;
                int leftPart = (pivot >= 2 && nums[pivot - 1] - nums[pivot - 2] == stride) ? prefixRun : 1;
                int rightPart = (pivot + 2 < total && nums[pivot + 2] - nums[pivot + 1] == stride) ? suffixRun[pivot + 1] : 1;
                int merged = leftPart + 1 + rightPart;
                if (merged > best) {
                    best = merged;
                }
            }

            if (pivot == 1) {
                prefixRun = 2;
            } else if (nums[pivot] - nums[pivot - 1] == nums[pivot - 1] - nums[pivot - 2]) {
                prefixRun++;
            } else {
                prefixRun = 2;
            }
        }

        if (prefixRun + 1 > best) {
            best = prefixRun + 1;
        }

        return best;
    }
}