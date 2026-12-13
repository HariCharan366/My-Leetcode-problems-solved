class Solution {
    public String replaceDigits(String s) {
        char[] symbols = s.toCharArray();
        for (int oddSlot = 1; oddSlot < symbols.length; oddSlot += 2) {
            int offset = symbols[oddSlot] - '0';
            symbols[oddSlot] = (char) (symbols[oddSlot - 1] + offset);
        }
        return String.valueOf(symbols);
    }
}