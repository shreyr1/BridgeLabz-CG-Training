import java.util.*;
class Data_Calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);
        int daysInMonth;
        switch (month) {
            case 2:
                boolean leapYear = (year % 400 == 0)
                        || (year % 4 == 0 && year % 100 != 0);
                daysInMonth = leapYear ? 29 : 28;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;
            default:
                daysInMonth = 31;
        }
        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;
            if (month < 12) {
                month++;
            } else {
                month = 1;
                year++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
    }
}