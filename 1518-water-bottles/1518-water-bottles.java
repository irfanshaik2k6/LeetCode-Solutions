class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int canDrink = numBottles;
        while ( numBottles >= numExchange ){ 
            int result = (numBottles) / numExchange;
            int leftOver = numBottles % numExchange;
            canDrink += result;
            numBottles = leftOver + result ;
        }
        return canDrink;
    }
}