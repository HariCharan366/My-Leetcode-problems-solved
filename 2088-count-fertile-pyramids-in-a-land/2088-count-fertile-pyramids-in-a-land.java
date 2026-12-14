class Solution {
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        if (rows < 2 || cols < 3) {
            return 0;
        }
        return scanPlots(grid, rows - 1, -1, -1, cols) + scanPlots(grid, 0, rows, 1, cols);
    }

    private int scanPlots(int[][] land, int firstRow, int stopRow, int delta, int width) {
        int[] baseLayer = new int[width];
        int[] activeLayer = new int[width];
        for (int col = 0; col < width; col++) {
            baseLayer[col] = land[firstRow][col];
        }

        int plotCount = 0;
        for (int r = firstRow + delta; r != stopRow; r += delta) {
            activeLayer[0] = land[r][0];
            activeLayer[width - 1] = land[r][width - 1];
            for (int c = 1; c < width - 1; c++) {
                if (land[r][c] == 1) {
                    int support = baseLayer[c - 1];
                    if (baseLayer[c] < support) {
                        support = baseLayer[c];
                    }
                    if (baseLayer[c + 1] < support) {
                        support = baseLayer[c + 1];
                    }
                    activeLayer[c] = support + 1;
                    plotCount += support;
                } else {
                    activeLayer[c] = 0;
                }
            }
            int[] swapRef = baseLayer;
            baseLayer = activeLayer;
            activeLayer = swapRef;
        }
        return plotCount;
    }
}