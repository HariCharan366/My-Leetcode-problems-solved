class Solution {
    public int findCenter(int[][] edges) {
        int[] firstLink = edges[0];
        int[] secondLink = edges[1];
        int hub = firstLink[1];

        if (firstLink[0] == secondLink[0] || firstLink[0] == secondLink[1]) {
            hub = firstLink[0];
        }

        return hub;
    }
}