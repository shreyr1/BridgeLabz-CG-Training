import java.util.*;
class Longest_Sequence_Length {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String cleaned = line.replaceAll("[^0-9-]+", " ").trim();
        if (cleaned.isEmpty()) {
            System.out.println("Longest Consecutive Run Length: 0");
            sc.close();
            return;
        }
        String[] values = cleaned.split("\\s+");
        int[] numbers = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            numbers[i] = Integer.parseInt(values[i]);
        }
        Arrays.sort(numbers);
        int longest = 1;
        int current = 1;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] == numbers[i - 1]) {
                continue;
            }
            if ((long) numbers[i] == (long) numbers[i - 1] + 1) {
                current++;
            } else {
                current = 1;
            }
            longest = Math.max(longest, current);
        }
        System.out.println("Longest Consecutive Run Length: " + longest);
    }
}
