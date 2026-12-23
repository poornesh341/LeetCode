class Solution {
    public int lengthOfLastWord(String s) {
        String ans = " ";
        int n = s.length() - 1;
        int i = n;
        while(i >= 0){
            char ch = s.charAt(i);
            if(ch != ' '){
                break;
            }
            i--;
        }
        n = i;
        for(int j = n; j>= 0 ;j--){
            char ch = s.charAt(j);
            if(ch == ' '){
                break;
            }
            else{
                ans = ans + ch;
            }
        }
        return ans.length() - 1;
    }
}