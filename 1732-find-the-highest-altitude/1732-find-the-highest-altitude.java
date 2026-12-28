class Solution {
    public int largestAltitude(int[] gain) {
        
        int n = gain.length;
        int[] result = new int[n+1];
        result[0] = 0;
        int sum = 0;
        for(int i = 0; i<n; i++){
            sum = result[i] + gain[i];
            result[i+1] = sum;
        }
        int max = 0;
        for(int x : result){
            if( max < x ){
                max = x;
            }
        }
        if( max < 0 ){
            return 0;
        }
        return max;
    }
}