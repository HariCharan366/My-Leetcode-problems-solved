class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        long firstBank = 0L;
        long secondBank = 0L;

        for (int lamp : bulbs) {
            int offset = lamp - 1;
            if (offset < 64) {
                firstBank ^= 1L << offset;
            } else {
                secondBank ^= 1L << (offset - 64);
            }
        }

        List<Integer> activeLamps = new ArrayList<>();
        while (firstBank != 0L) {
            int lowBit = Long.numberOfTrailingZeros(firstBank);
            activeLamps.add(lowBit + 1);
            firstBank &= firstBank - 1;
        }
        while (secondBank != 0L) {
            int lowBit = Long.numberOfTrailingZeros(secondBank);
            activeLamps.add(lowBit + 65);
            secondBank &= secondBank - 1;
        }

        return activeLamps;
    }
}