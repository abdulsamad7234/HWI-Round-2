class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));

            if((leftChar < 'a' || leftChar > 'z') && (leftChar < '0' || leftChar > '9')){
                left++;
                continue;
            }

            if((rightChar < 'a' || rightChar > 'z') && (rightChar < '0' || rightChar > '9')){
                right--;
                continue;
            }

            leftChar = Character.toLowerCase(s.charAt(left));
            rightChar = Character.toLowerCase(s.charAt(right));

            if(leftChar != rightChar){
                return false;
            }

            left++;
            right--;
            
        }

        return true;
    }
}