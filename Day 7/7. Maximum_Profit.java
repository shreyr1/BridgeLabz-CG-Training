import java.util.Scanner;

class Maximum_Profit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] prices = new int[6];
        for (int i = 0; i < prices.length; i++) {
            prices[i] = sc.nextInt();
        }
        int lowestPrice = prices[0];
        int bestProfit = 0;
        int bestBuyPrice = 0;
        int bestSellPrice = 0;
        for (int i = 1; i < prices.length; i++) {
            int todayProfit = prices[i] - lowestPrice;
            if (todayProfit > bestProfit) {
                bestProfit = todayProfit;
                bestBuyPrice = lowestPrice;
                bestSellPrice = prices[i];
            }
            if (prices[i] < lowestPrice) {
                lowestPrice = prices[i];
            }
        }
        if (bestProfit == 0) {
            System.out.println("Best Trade Profit: Rs 0 (No profitable trade)");
        } else {
            System.out.printf("Best Trade Profit: Rs %d (Buy @ Rs %d, Sell @ Rs %d)%n", bestProfit, bestBuyPrice, bestSellPrice);
        }
    }
}
