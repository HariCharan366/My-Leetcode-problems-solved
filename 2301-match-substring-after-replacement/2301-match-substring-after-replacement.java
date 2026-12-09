class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canConvert = new boolean[128][128];
        for (int code = 0; code < 128; code++) {
            canConvert[code][code] = true;
        }
        for (char[] rule : mappings) {
            canConvert[rule[0]][rule[1]] = true;
        }
        char[] sourceArr = s.toCharArray();
        char[] patternArr = sub.toCharArray();
        int maxStart = sourceArr.length - patternArr.length;

        for (int anchor = 0; anchor <= maxStart; anchor++) {
            boolean matched = true;
            for (int step = 0; step < patternArr.length; step++) {
                if (!canConvert[patternArr[step]][sourceArr[anchor + step]]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }
        return false;
    }
}