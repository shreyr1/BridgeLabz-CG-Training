import java.util.Scanner;

class Urgency_Tier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean fragile = sc.next().equalsIgnoreCase("Yes");
        boolean perishable = sc.next().equalsIgnoreCase("Yes");
        boolean express = sc.next().equalsIgnoreCase("Yes");
        int distance = sc.nextInt();
        int score = 0;
        if (fragile) {
            score += 40;
        }
        if (perishable) {
            score += 50;
        }
        if (express) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }
        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }
        System.out.printf("Priority Score: %d | Tier: %s%n", score, tier);
    }
}
