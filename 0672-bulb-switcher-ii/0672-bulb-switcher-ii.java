class Solution {
    public int flipLights(int n, int presses) {
        int activeBulbs = n < 6 ? n : 6;
        boolean[] seenPatterns = new boolean[64];
        int uniqueCount = 0;

        for (int mask = 0; mask < 16; mask++) {
            int paritySum = Integer.bitCount(mask);
            if (paritySum <= presses && ((presses - paritySum) & 1) == 0) {
                int flipAll = mask & 1;
                int flipEven = (mask >> 1) & 1;
                int flipOdd = (mask >> 2) & 1;
                int flipStepThree = (mask >> 3) & 1;

                int stateCode = 0;
                for (int label = 1; label <= activeBulbs; label++) {
                    int toggled = flipAll;
                    if ((label & 1) == 0) {
                        toggled ^= flipEven;
                    } else {
                        toggled ^= flipOdd;
                    }
                    if (label % 3 == 1) {
                        toggled ^= flipStepThree;
                    }
                    stateCode |= toggled << (label - 1);
                }

                if (!seenPatterns[stateCode]) {
                    seenPatterns[stateCode] = true;
                    uniqueCount++;
                }
            }
        }

        return uniqueCount;
    }
}