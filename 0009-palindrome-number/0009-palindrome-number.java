class Solution {
    public boolean isPalindrome(int z) {
        if (z<0 || (z !=0 && z % 10 ==0)){
            return false;
        }
        int reversehalf = 0;
        while(z > reversehalf){
            reversehalf = reversehalf * 10 + z % 10;
            z /= 10;
        }
        return z == reversehalf || z == reversehalf / 10;
    }
}