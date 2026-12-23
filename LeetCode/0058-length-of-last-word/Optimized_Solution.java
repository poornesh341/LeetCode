class Optimized_Solution {
    public int lengthOfLastWord(String s) {
        // somewhat optimized
        int i = s.length() - 1;
        while(i >= 0 && s.charAt(i) == ' '){
            i--;
        }
        int count = 0;// ans variable increases the space as strings are immutable
        while(i >= 0 && s.charAt(i) != ' '){
            count++;
            i--;
        }
        return count;
    }
}
