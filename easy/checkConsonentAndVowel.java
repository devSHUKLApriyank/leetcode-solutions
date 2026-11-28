class Solution {
    static int checkString(String s) {
        // code here
        int vowels = 0;
        int consonents = 0;
        
        for(int i = 0 ; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowels ++;
            }else{
                consonents++;
            }
        }
        if(vowels > consonents){
            return 1;
        }else if(vowels < consonents){
            return -1;
        }else{
            return 0;
        }
    }
}
