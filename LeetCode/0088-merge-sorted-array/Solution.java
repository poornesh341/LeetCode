class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m + n -1;
        while(n != 0 && m != 0){
            if(nums2[n-1] > nums1[m-1]){
                nums1[i] = nums2[n-1];
                n--;
            } else {
                nums1[i] = nums1[m-1];
                m--;
            }
            i--;
        }
        while(i >= 0 && m != 0){
            nums1[i] = nums1[m-1];
            i--;
            m--;
        }
        while(i >= 0 && n != 0){
            nums1[i] = nums2[n-1];
            i--;
            n--;
        }
    }
}