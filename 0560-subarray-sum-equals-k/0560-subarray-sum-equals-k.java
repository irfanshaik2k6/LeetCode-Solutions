class Solution {
    public int subarraySum(int[] nums, int k) {

        int j = 0, count = 0;
        while( j < nums.length){
            int sum = 0;
            for ( int i = j; i < nums.length; i++ ){
                sum += nums[i];
                if( sum == k ){
                    count++;
                }
            }
            j++;
        }
        return count;
    }
}