class Solution {
    public int secondHighest(String s) {
        int topOne = -1;
        int topTwo = -1;

        for (int idx = 0; idx < s.length(); idx++) {
            char symbol = s.charAt(idx);
            if (!Character.isDigit(symbol)) {
                continue;
            }

            int numeral = symbol - '0';
            if (numeral > topOne) {
                topTwo = topOne;
                topOne = numeral;
            } else if (numeral < topOne && numeral > topTwo) {
                topTwo = numeral;
            }
        }

        return topTwo;
    }
}