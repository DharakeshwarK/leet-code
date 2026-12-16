class Solution {
    public static int maxProfit(int[] prices) {    if (prices.length == 0) return 0;    int min = prices[0], best = 0;    for (int i = 1; i < prices.length; i++) {        int profit = prices[i] - min;        if (profit > best) best = profit;        if (prices[i] < min) min = prices[i];    }    return best; }
}