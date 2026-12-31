class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder stb = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            char ch = Character.toLowerCase(s.charAt(i));

            if(ch >= 'a' && ch <= 'z'){
                stb.append(ch);
            }
            if(ch >= '0' && ch <= '9'){
                stb.append(ch);
            }
        }

        return check(stb);
    }
    

    boolean check(StringBuilder s){
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}