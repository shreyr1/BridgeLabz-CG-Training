import java.util.Scanner;

class Operating_Mode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char seasonCode = sc.next().toUpperCase().charAt(0);
        double temperature = sc.nextDouble();
        String season;
        String mode;
        if (seasonCode == 'S') {
            season = "Summer";
            if (temperature > 28) {
                mode = "High Cool";
            }
            else if (temperature >= 23) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }
        }
        else if (seasonCode == 'W') {
            season = "Winter";
            if (temperature < 16) {
                mode = "High Heat";
            }
            else if (temperature <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }
        }
        else{
            System.out.println("Invalid season");
            return;
        }
        System.out.printf("Season: %s | Temp: %.0f C -> Mode: %s%n", season, temperature, mode);
    }
}
