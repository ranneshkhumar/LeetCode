class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        // Initial states: buying reduces our balance, selling increases it
        int buy1 = -prices[0];
        int sell1 = 0;
        int buy2 = -prices[0];
        int sell2 = 0;

        for (int i = 1; i < prices.length; i++) {
            int price = prices[i];

            // 1. Lowest cost to buy the 1st stock
            buy1 = Math.max(buy1, -price);
            
            // 2. Max profit after selling the 1st stock
            sell1 = Math.max(sell1, buy1 + price);
            
            // 3. Max profit left after buying the 2nd stock (using profits from sell1)
            buy2 = Math.max(buy2, sell1 - price);
            
            // 4. Max total profit after selling the 2nd stock
            sell2 = Math.max(sell2, buy2 + price);
        }

        return sell2;
    }
}
