class Solution {
    public boolean isPalindrome(String s) {
        
        
        String str1 = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        for (int i=0,j=str1.length()-1;i<j;i++, j--) {
            if(str1.charAt(i)==str1.charAt(j)){ 
                continue;

            } else {
                return false;
            }
        }

        return true;
    }
}
