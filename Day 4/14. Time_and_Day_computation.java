import java.util.Scanner;

class Time_and_Day_computation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();
        int totalMinutes = hour * 60 + minute + duration;
        int daysAhead = totalMinutes / (24 * 60);
        int arrivalMinutes = totalMinutes % (24 * 60);
        int arrivalHour = arrivalMinutes / 60;
        int arrivalMinute = arrivalMinutes % 60;
        System.out.printf("Arrival Time: %02d:%02d (+%d day%s)%n", arrivalHour, arrivalMinute, daysAhead, daysAhead == 1 ? "" : "s");
    }
}
