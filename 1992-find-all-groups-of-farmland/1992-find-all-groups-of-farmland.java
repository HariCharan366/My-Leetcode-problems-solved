class Solution {
    public int[][] findFarmland(int[][] land) {
        int totalRows = land.length;
        int totalCols = land[0].length;
        List<int[]> plots = new ArrayList<>();

        for (int rIdx = 0; rIdx < totalRows; rIdx++) {
            for (int cIdx = 0; cIdx < totalCols; cIdx++) {
                if (land[rIdx][cIdx] == 1) {
                    boolean topOpen = (rIdx == 0 || land[rIdx - 1][cIdx] == 0);
                    boolean leftOpen = (cIdx == 0 || land[rIdx][cIdx - 1] == 0);
                    if (topOpen && leftOpen) {
                        int bottomEdge = rIdx;
                        while (bottomEdge + 1 < totalRows && land[bottomEdge + 1][cIdx] == 1) {
                            bottomEdge++;
                        }
                        int rightEdge = cIdx;
                        while (rightEdge + 1 < totalCols && land[rIdx][rightEdge + 1] == 1) {
                            rightEdge++;
                        }
                        plots.add(new int[] { rIdx, cIdx, bottomEdge, rightEdge });
                        cIdx = rightEdge;
                    }
                }
            }
        }

        return plots.toArray(new int[plots.size()][]);
    }
}