class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length;
        int left = 0;
        int right = n - 1;
        while(left < right){
            int temp = citations[left];
            citations[left] = citations[right];
            citations[right] = temp;

            left ++;
            right --;
        }
        int i = 0;
        while(i < n){
            if(citations[i] < i+1){
                break;
            }
            i++;
        }
        return i;
    }
}