import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freqTable = new HashMap<>();
        for (String token : arr) {
            freqTable.merge(token, 1, Integer::sum);
        }

        int uniqueFound = 0;
        for (String item : arr) {
            if (freqTable.get(item) == 1) {
                uniqueFound++;
                if (uniqueFound == k) {
                    return item;
                }
            }
        }

        return "";
    }
}