import java.util.Scanner;

class Charges_Calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        boolean peakSeason = sc.next().equalsIgnoreCase("Yes");
        boolean weekend = sc.next().equalsIgnoreCase("Yes");
        boolean breakfast = sc.next().equalsIgnoreCase("Yes");
        double baseRate;
        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }
        double nightlyRate = baseRate;
        if (peakSeason) {
            nightlyRate *= 1.25;
        }
        if (weekend) {
            nightlyRate += 500;
        }
        if (breakfast) {
            nightlyRate += 350;
        }
        double total = nightlyRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
