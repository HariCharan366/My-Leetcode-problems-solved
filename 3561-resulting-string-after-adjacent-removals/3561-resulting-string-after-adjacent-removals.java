class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            int n = sb.length();
            if(n > 0 && (Math.abs(c - sb.charAt(n - 1)) == 1 || Math.abs(c - sb.charAt(n - 1)) == 25)){
                sb.deleteCharAt(n - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}