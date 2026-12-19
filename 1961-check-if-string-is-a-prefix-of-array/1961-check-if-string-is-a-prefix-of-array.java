class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int targetLen = s.length();
        int cursor = 0;

        for (String piece : words) {
            int pieceLen = piece.length();
            if (cursor + pieceLen > targetLen) {
                return false;
            }
            for (int offset = 0; offset < pieceLen; offset++) {
                if (s.charAt(cursor + offset) != piece.charAt(offset)) {
                    return false;
                }
            }
            cursor += pieceLen;
            if (cursor == targetLen) {
                return true;
            }
        }

        return false;
    }
}