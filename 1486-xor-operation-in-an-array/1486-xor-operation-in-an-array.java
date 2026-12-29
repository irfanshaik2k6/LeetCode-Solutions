class Solution {
    public int xorOperation(int n, int start) {
        int[] nums = new int[n];
        nums[0] = start;
        int i = 1;
        int result = start;
        while (i < n){
            nums[i] = start + 2 * i;
            result ^= nums[i];
            i++;
        }
        return result;

    }
}