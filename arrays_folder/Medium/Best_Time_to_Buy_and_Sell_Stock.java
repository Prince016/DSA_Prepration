package arrays_folder.Medium;

public class Best_Time_to_Buy_and_Sell_Stock {


    //    -------------< My_Solution >----------------------------
    public int maxProfit_(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int cost = prices[i] - minPrice;

            if (cost > 0) maxProfit = Math.max(maxProfit, cost);

            if (minPrice > prices[i]) {
                minPrice = prices[i];
            }

        }
        return maxProfit;
    }

    //    -------------< Original Solution >----------------------------
    public int maxProfit(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int cost = prices[i] - minPrice;
            maxProfit = Math.max(maxProfit, cost);
            minPrice = Math.min(minPrice, prices[i]);
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        Best_Time_to_Buy_and_Sell_Stock obj = new Best_Time_to_Buy_and_Sell_Stock();

        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println(" My Result -> " + obj.maxProfit_(prices));
        System.out.println(" Original Result -> " + obj.maxProfit(prices));
    }
}
