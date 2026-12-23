class Solution {
    public int maxProfit(int[] prices) {
        int result = 0;
        int sell = 0, buy = 0;
        int n = prices.length;
        while (sell < n) {
            if (prices[sell] > prices[buy])
                result = Math.max(result, prices[sell] - prices[buy]);
            else
                buy = sell;
            sell++;
        }
        return result;
    }
}
