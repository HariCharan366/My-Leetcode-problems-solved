class Solution {
    public int minimumBuckets(String hamsters) {
        int totalLen = hamsters.length();
        int bowlsUsed = 0;
        int pos = 0;

        while (pos < totalLen) {
            if (hamsters.charAt(pos) == 'H') {
                if (pos + 1 < totalLen && hamsters.charAt(pos + 1) == '.') {
                    bowlsUsed++;
                    pos += 3;
                } else if (pos > 0 && hamsters.charAt(pos - 1) == '.') {
                    bowlsUsed++;
                    pos++;
                } else {
                    return -1;
                }
            } else {
                pos++;
            }
        }

        return bowlsUsed;
    }
}