package Prepration.codepractise.array;
//Explanation: Buy for price 1 and sell for price 9.
public class StockBuySellProfit {
    public static void main(String[] args) {
        int arr[] = {7, 10, 1, 3, 6, 9, 2};
        int profit = 0, min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            profit = Math.max(profit, arr[i]- min);
            min = Math.min(min, arr[i]);
        }
        System.out.println("Max profit BY single:"+ profit);
        findMaxProfitByMultipleTransaction();
    }
    /*
    Input: prices[] = [100, 180, 260, 310, 40, 535, 695]
Output: 865
Explanation: Buy the stock on day 0 and sell it on day 3 = 310 - 100 = 210 and Buy the stock on day 4 and sell it on day 6 = 695 - 40 = 655 so the Maximum Profit  is = 210 + 655 = 865.
    * */
    static void findMaxProfitByMultipleTransaction() {
        int  prices[] = {100, 180, 260, 310, 40, 535, 695};
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                maxProfit += prices[i] - prices[i - 1];
            }
        }
        System.out.println("Max profit by multiple transaction:"+ maxProfit);
    }
}
