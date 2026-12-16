class Solution {
    public int mySqrt(int x) {
        //linear-search
        int i = 1;
        while(i <= x/i){
            i++;
        }
        return i - 1;
    }
}