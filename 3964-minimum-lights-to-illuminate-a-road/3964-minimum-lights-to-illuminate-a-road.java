class Solution {
    public int minLights(int[] lights) {
        int roadLen = lights.length;
        boolean[] litFromRight = new boolean[roadLen];
        int minLeftBound = roadLen;

        for (int pos = roadLen - 1; pos >= 0; pos--) {
            int radius = lights[pos];
            if (radius > 0) {
                int leftEdge = pos - radius;
                if (leftEdge < minLeftBound) {
                    minLeftBound = leftEdge;
                }
            }
            if (minLeftBound <= pos) {
                litFromRight[pos] = true;
            }
        }

        int maxRightBound = -1;
        int extraReach = -1;
        int installed = 0;

        for (int spot = 0; spot < roadLen; spot++) {
            int power = lights[spot];
            if (power > 0) {
                int rightEdge = spot + power;
                if (rightEdge > maxRightBound) {
                    maxRightBound = rightEdge;
                }
            }
            if (!litFromRight[spot] && spot > maxRightBound && spot > extraReach) {
                installed++;
                extraReach = spot + 2;
            }
        }

        return installed;
    }
}