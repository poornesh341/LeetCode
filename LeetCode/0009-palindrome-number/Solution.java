class Solution {
    public boolean isPalindrome(int x) {
        if(x == 0){
            return true;
        }
        if(x < 0 || x%10 == 0){
            return false;
        }
        int temp;
        int rev = 0;
        while(x > rev){ // only checking the half part 
            temp = x % 10;
            rev = rev*10 + temp;
            x = x/10;
        }
        return x == rev || x == rev/10;
    }
}