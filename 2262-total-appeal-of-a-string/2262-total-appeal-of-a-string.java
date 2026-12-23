class Solution {
    public long appealSum(String s) {
        int size = s.length();
        int[] priorSpot = new int[26];
        long grandTotal = 0;

        for (int step = 0; step < size; step++) {
            int letterIdx = s.charAt(step) - 'a';
            long leftChoices = (step + 1) - priorSpot[letterIdx];
            long rightChoices = size - step;
            grandTotal += leftChoices * rightChoices;
            priorSpot[letterIdx] = step + 1;
        }

        return grandTotal;
    }
}