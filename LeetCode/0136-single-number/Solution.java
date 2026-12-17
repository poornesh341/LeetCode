class Solution {
    public int singleNumber(int[] nums) {
        // sorting gives answer but O(nlogn)
        // xor - optimal approach
        int ans = 0;
        for(int num : nums){
            ans = ans ^ num;
        }
        return ans;
    }
}