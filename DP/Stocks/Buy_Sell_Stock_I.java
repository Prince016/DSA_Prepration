package DP.Stocks;

public class Buy_Sell_Stock_I {

	public int maxProfit(int[] prices) {
		int min = prices[0];
		int profit = 0;
		for (int i = 1; i < prices.length; i++) {
			int cost = prices[i] - min;
			profit = Math.max(profit, cost);
			min = Math.min(min, prices[i]);
		}
		return profit;
	}

	public static void main(String[] args) {
		Buy_Sell_Stock_I obj = new Buy_Sell_Stock_I();
		int arr[] = { 7, 1, 5, 3, 6, 4 };
		System.out.println("Result --> " + obj.maxProfit(arr));
	}
}
