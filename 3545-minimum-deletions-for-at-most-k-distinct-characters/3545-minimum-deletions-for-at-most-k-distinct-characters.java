class Solution {
    public int minDeletion(String s, int k) {
        int strLen = s.length();
        int[] letterTally = new int[26];
        int uniqueLetters = 0;

        for (int pos = 0; pos < strLen; pos++) {
            int bucketIdx = s.charAt(pos) - 'a';
            if (letterTally[bucketIdx] == 0) {
                uniqueLetters++;
            }
            letterTally[bucketIdx]++;
        }

        int excess = uniqueLetters - k;
        if (excess <= 0) {
            return 0;
        }

        int[] tallyBuckets = new int[strLen + 1];
        for (int amount : letterTally) {
            if (amount > 0) {
                tallyBuckets[amount]++;
            }
        }

        int removed = 0;
        for (int occurrence = 1; occurrence <= strLen && excess > 0; occurrence++) {
            int available = tallyBuckets[occurrence];
            if (available > 0) {
                int dropCount = available < excess ? available : excess;
                removed += dropCount * occurrence;
                excess -= dropCount;
            }
        }

        return removed;
    }
}