import java.util.Scanner;

class Water_Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usage = sc.nextDouble();
        double usageCharge = Math.min(usage, 20) * 15;
        if (usage > 20) {
            usageCharge += (Math.min(usage, 50) - 20) * 28;
        }
        if (usage > 50) {
            usageCharge += (usage - 50) * 42;
        }
        double rebate = usage < 15 ? 100 : 0;
        double levy = usage > 60 ? usageCharge * 0.12 : 0;
        double total = usageCharge - rebate + levy;
        System.out.printf("Usage Charge: Rs %.2f", usageCharge);
        if (levy > 0) {
            System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        }
        if (rebate > 0) {
            System.out.printf(" | Rebate: Rs %.2f", rebate);
        }
        System.out.printf(" | Total: Rs %.2f%n", total);
    }
}
