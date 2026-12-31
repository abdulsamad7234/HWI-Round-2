class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        StringBuilder stb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == ' '){
                while(s.charAt(i) == ' '){
                    i++;
                }
                stb.append(' ');
                stb.append(s.charAt(i));
            }else{
                stb.append(s.charAt(i));
            }
        }

        reverse(0, stb.length() - 1, stb);
        
        int left = 0;
        for(int i = 0; i < stb.length(); i++){
            if(stb.charAt(i) == ' '){
                reverse(left, i - 1, stb);
                left = i + 1;
            }
        }

        reverse(left, stb.length() - 1, stb);

        return stb.toString();

    }

    void reverse(int i, int j, StringBuilder stb){
        while(i < j){
            char temp = stb.charAt(i);
            stb.setCharAt(i, stb.charAt(j));
            stb.setCharAt(j, temp);
            i++;
            j--;
        }
    }
}