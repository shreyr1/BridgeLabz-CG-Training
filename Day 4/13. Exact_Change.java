import java.util.Scanner;

class Exact_Change {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int fare = sc.nextInt();
        int change = paid - fare;
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        StringBuilder breakdown = new StringBuilder();
        int remaining = change;
        for (int denomination : denominations) {
            int count = remaining / denomination;
            remaining %= denomination;
            if (count > 0) {
                if (breakdown.length() > 0) {
                    breakdown.append(" | ");
                }
                breakdown.append(denomination).append("x").append(count);
            }
        }
        System.out.println("Change Owed: Rs " + change + " " + breakdown);
    }
}
