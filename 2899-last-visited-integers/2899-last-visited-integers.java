class Solution {
    public List<Integer> lastVisitedIntegers(int[] nums) {
        List<Integer> seen = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        int k = 0;

        for( int i=0; i<nums.length; i++ ){
            if(nums[i] != -1){
                seen.addFirst(nums[i]);
                k = 0;
            }
            else if(nums[i] == -1 && k < seen.size() ){
                ans.add(seen.get(k));
                k++;
            }
            else if(nums[i] == -1 && k >= seen.size() ){
                ans.add(nums[i]);
            }
        }
        return ans;
    }
}