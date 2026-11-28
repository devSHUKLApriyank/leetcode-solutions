class Solution {
    boolean isPalindrome(String s) {
        // code here
        int l = 0 ; 
        int r = s.length()-1;
        
        while(l<r){
            if(s.charAt(l) == s.charAt(r)){
                l++;
                r--;
            }else{
                return false;
            }
        }
        return true;
    }
}