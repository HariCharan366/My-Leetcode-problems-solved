class Solution {
    public int bulbSwitch(int n) {
        if (n < 2) {
            return n;
        }

        long lowBound = 1;
        long highBound = n / 2;
        long litCount = 1;

        while (lowBound <= highBound) {
            long probe = lowBound + ((highBound - lowBound) >> 1);
            long squared = probe * probe;
            if (squared == n) {
                return (int) probe;
            }
            if (squared < n) {
                litCount = probe;
                lowBound = probe + 1;
            } else {
                highBound = probe - 1;
            }
        }
        return (int) litCount;
    }
}