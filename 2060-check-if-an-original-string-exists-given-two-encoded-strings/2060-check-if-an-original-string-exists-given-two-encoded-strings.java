class Solution {
    private char[] symbolsA;
    private char[] symbolsB;
    private int[][] optionsA;
    private int[][] optionsB;
    private int[] floorRemA;
    private int[] ceilRemA;
    private int[] floorRemB;
    private int[] ceilRemB;
    private int zeroOffset;
    private boolean[][][] deadState;

    private static class ParsedSeq {
        final char[] symbols;
        final int[][] options;
        final int[] floorRem;
        final int[] ceilRem;
        final int largestJump;

        ParsedSeq(String raw) {
            int rawLen = raw.length();
            char[] tempSym = new char[rawLen];
            int[][] tempOpt = new int[rawLen][];
            int size = 0;
            int peak = 0;
            int cursor = 0;

            while (cursor < rawLen) {
                char ch = raw.charAt(cursor);
                if (ch >= 'a' && ch <= 'z') {
                    tempSym[size] = ch;
                    size++;
                    cursor++;
                } else {
                    int finish = cursor;
                    while (finish < rawLen && raw.charAt(finish) >= '1' && raw.charAt(finish) <= '9') {
                        finish++;
                    }
                    int[] values = buildSpans(raw, cursor, finish);
                    tempOpt[size] = values;
                    int top = values[values.length - 1];
                    if (top > peak) {
                        peak = top;
                    }
                    size++;
                    cursor = finish;
                }
            }

            symbols = new char[size];
            options = new int[size][];
            floorRem = new int[size + 1];
            ceilRem = new int[size + 1];

            for (int idx = 0; idx < size; idx++) {
                symbols[idx] = tempSym[idx];
                options[idx] = tempOpt[idx];
            }

            for (int idx = size - 1; idx >= 0; idx--) {
                if (symbols[idx] != 0) {
                    floorRem[idx] = floorRem[idx + 1] + 1;
                    ceilRem[idx] = ceilRem[idx + 1] + 1;
                } else {
                    int[] vals = options[idx];
                    floorRem[idx] = floorRem[idx + 1] + vals[0];
                    ceilRem[idx] = ceilRem[idx + 1] + vals[vals.length - 1];
                }
            }

            largestJump = peak;
        }

        private static int[] buildSpans(String text, int start, int end) {
            int digits = end - start;
            if (digits == 1) {
                return new int[] { text.charAt(start) - '0' };
            }
            if (digits == 2) {
                int first = text.charAt(start) - '0';
                int second = text.charAt(start + 1) - '0';
                return new int[] { first + second, first * 10 + second };
            }
            int first = text.charAt(start) - '0';
            int second = text.charAt(start + 1) - '0';
            int third = text.charAt(start + 2) - '0';
            int separate = first + second + third;
            int leftPair = first * 10 + second + third;
            int rightPair = first + second * 10 + third;
            int full = first * 100 + second * 10 + third;
            if (leftPair == rightPair) {
                return new int[] { separate, leftPair, full };
            }
            return new int[] { separate, leftPair, rightPair, full };
        }
    }

    public boolean possiblyEquals(String s1, String s2) {
        ParsedSeq seqA = new ParsedSeq(s1);
        ParsedSeq seqB = new ParsedSeq(s2);

        if (seqA.ceilRem[0] < seqB.floorRem[0] || seqA.floorRem[0] > seqB.ceilRem[0]) {
            return false;
        }

        symbolsA = seqA.symbols;
        symbolsB = seqB.symbols;
        optionsA = seqA.options;
        optionsB = seqB.options;
        floorRemA = seqA.floorRem;
        ceilRemA = seqA.ceilRem;
        floorRemB = seqB.floorRem;
        ceilRemB = seqB.ceilRem;

        zeroOffset = seqB.largestJump;
        int width = seqA.largestJump + seqB.largestJump + 1;
        deadState = new boolean[symbolsA.length + 1][symbolsB.length + 1][width];

        return probe(0, 0, 0);
    }

    private boolean probe(int posA, int posB, int lead) {
        if (posA == symbolsA.length && posB == symbolsB.length) {
            return lead == 0;
        }
        if (lead + floorRemA[posA] > ceilRemB[posB] || lead + ceilRemA[posA] < floorRemB[posB]) {
            return false;
        }

        int slot = lead + zeroOffset;
        if (deadState[posA][posB][slot]) {
            return false;
        }
        deadState[posA][posB][slot] = true;

        if (lead == 0) {
            if (symbolsA[posA] != 0 && symbolsB[posB] != 0) {
                return symbolsA[posA] == symbolsB[posB] && probe(posA + 1, posB + 1, 0);
            }
            if (symbolsA[posA] == 0) {
                for (int step : optionsA[posA]) {
                    if (probe(posA + 1, posB, step)) {
                        return true;
                    }
                }
                return false;
            }
            for (int step : optionsB[posB]) {
                if (probe(posA, posB + 1, -step)) {
                    return true;
                }
            }
            return false;
        }

        if (lead > 0) {
            if (symbolsB[posB] != 0) {
                return probe(posA, posB + 1, lead - 1);
            }
            for (int step : optionsB[posB]) {
                if (probe(posA, posB + 1, lead - step)) {
                    return true;
                }
            }
            return false;
        }

        if (symbolsA[posA] != 0) {
            return probe(posA + 1, posB, lead + 1);
        }
        for (int step : optionsA[posA]) {
            if (probe(posA + 1, posB, lead + step)) {
                return true;
            }
        }
        return false;
    }
}