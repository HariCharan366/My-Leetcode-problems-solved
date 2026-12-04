class Solution {
    public int firstMatchingIndex(String s) {
        for(int i =0,n = s.length(); i<= n/2; i++)
        if(s.charAt(i) == s.charAt(n - i -1)) return i;
        return -1;
    }
}