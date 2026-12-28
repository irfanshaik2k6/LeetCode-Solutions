class Solution {
    public double average(int[] salary) {
        int min = salary[0];
        int max = salary[0];

        for(int x : salary){
            if( x < min ) min = x;
            if( x > max ) max = x;
        }
        double sum = 0;
        int k = 0;
        for ( int i = 0; i<salary.length; i++ ){
            if(salary[i] != min && salary[i] != max){
                sum += salary[i];
                k++;
            }
        }
        return (double) (sum/k) ;
    }
}