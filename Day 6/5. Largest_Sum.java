import java.util.Scanner;
class Largest_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] profits = new int[8];
        for (int i = 0; i < profits.length; i++) {
            profits[i] = sc.nextInt();
        }
        int currentSum = profits[0];
        int bestSum = profits[0];
        for (int i = 1; i < profits.length; i++) {
            currentSum = Math.max(profits[i], currentSum + profits[i]);
            bestSum = Math.max(bestSum, currentSum);
        }
        System.out.println("Best Unbroken Streak Total: " + bestSum);
    }
}
