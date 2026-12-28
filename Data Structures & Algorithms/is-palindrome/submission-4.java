class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String temps="";
        for(char chars : s.toCharArray()){
            if((chars >= 'a' && chars <= 'z') || (chars >= 'A' && chars <= 'Z') || (chars >= '0' && chars <= '9')  ){
                temps = temps+chars;
            }
        }
        int sLen = temps.length();
        int left =0, right = sLen-1;
        while(left < right){
            if(temps.charAt(left) != temps.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
