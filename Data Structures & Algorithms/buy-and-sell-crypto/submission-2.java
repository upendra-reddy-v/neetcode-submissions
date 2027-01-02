class Solution {
    public int maxProfit(int[] prices) {
        int windowMin = prices[0];
        int maxProfit = 0;
        for(int i = 1; i < prices.length; i++){
            int sellingPrice = prices[i];
            if(sellingPrice > windowMin && maxProfit < (sellingPrice - windowMin)){
                maxProfit = sellingPrice - windowMin;
            }
            if(windowMin > sellingPrice){
                windowMin = sellingPrice;
            }

        }
        return maxProfit;
    }
}

