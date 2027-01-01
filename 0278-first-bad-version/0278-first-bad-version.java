public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int earliest = 1;
        int latest = n;

        while (earliest < latest) {
            int candidate = (earliest + latest) >>> 1;
            if (isBadVersion(candidate)) {
                latest = candidate;
            } else {
                earliest = candidate + 1;
            }
        }

        return earliest;
    }
}