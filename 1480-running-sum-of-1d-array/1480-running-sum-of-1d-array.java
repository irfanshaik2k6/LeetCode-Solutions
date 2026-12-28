class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> runningSum = new ArrayList<>();
        int total = 0;
        for(int x : nums){
            total += x;
        }
        int leftSum = 0;
        for(int i = n-1; i>=0; i--){
            runningSum.addFirst(total);
            total = total - nums[i]; 
        }
        int[] arr = new int[runningSum.size()];
        for( int i=0; i<n; i++)
            arr[i] = runningSum.get(i);
        return arr;
    }
}