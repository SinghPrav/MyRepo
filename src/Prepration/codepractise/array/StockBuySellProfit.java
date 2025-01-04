package Prepration.codepractise.array;

public class StockBuySellProfit {
    public static void main(String[] args) {
        int arr[] = {7, 10, 1, 3, 6, 9, 2};
        int profit = 0, min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            profit = Math.max(profit, arr[i]- min);
            min = Math.min(min, arr[i]);
        }
        System.out.println("Max profit:"+ profit);
    }
}
