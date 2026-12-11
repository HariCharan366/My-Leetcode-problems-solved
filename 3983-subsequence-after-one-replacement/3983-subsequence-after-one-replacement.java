class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int patLen = s.length();
        int txtLen = t.length();
        if (patLen > txtLen) {
            return false;
        }
        int[] prefixStop = new int[patLen + 1];
        Arrays.fill(prefixStop, txtLen);
        prefixStop[0] = -1;
        int scanPtr = 0;
        for (int slot = 0; slot < patLen; slot++) {
            char needed = s.charAt(slot);
            while (scanPtr < txtLen && t.charAt(scanPtr) != needed) {
                scanPtr++;
            }
            if (scanPtr == txtLen) {
                break;
            }
            prefixStop[slot + 1] = scanPtr;
            scanPtr++;
        }
        if (prefixStop[patLen] < txtLen) {
            return true;
        }
        int suffixEdge = txtLen;
        for (int slot = patLen - 1; slot >= 0; slot--) {
            if (prefixStop[slot] + 1 < suffixEdge) {
                return true;
            }
            char needed = s.charAt(slot);
            suffixEdge--;
            while (suffixEdge >= 0 && t.charAt(suffixEdge) != needed) {
                suffixEdge--;
            }
            if (suffixEdge < 0) {
                break;
            }
        }
        return false;
    }
}