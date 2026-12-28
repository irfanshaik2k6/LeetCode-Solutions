class Solution {
    public double average(int[] salary) {
        int min = salary[0];
        int max = salary[0];
        double sum = 0;
        for(int x : salary){
            sum += x;
            if(x<min) min = x;
            if(x>max) max = x;
        }
        return (double) (sum-max-min)/(salary.length -2);
    }
}