class Solution {
    /* Check edge case where max profit available under constraints occurs then
        Create a sliding window starting with 0-0.  
        Time complexity: O(n) 
        Space complexity: O(1) - in place calculations -> numerical space complexity
    */
    public int maxProfit(int[] prices) {
        // Starter sliding window: 0-0
        int buyIndex = 0;
        int buy = prices[0];
        int sellIndex = 0;
        int sell = prices[0];
        int profit = prices[0]- prices[0];

        // Edge case: greatest profit is 100 with max 100 and min 1 in question. 
        // Other edge cases could check for: All same price or first day is 1...
        List priceList = Arrays.asList(prices);
        if (priceList.contains(100) && priceList.contains(1)) {
            if (priceList.indexOf(100) > priceList.indexOf(1)) {
                return 99;
            }
        }
        
        // Brute force iterate through array calculating potential profit
        for (int i = 1; i < prices.length; i++) {
            int sellTodayPrice = prices[i];

            if (prices[i] < buy) {
                buyIndex = i;
                buy = prices[i];
            } if (sellTodayPrice - buy > profit) {
                sell = prices[i];
                sellIndex = i;
                profit = sell - buy;
            } 
        }
        return profit;
    }
}
