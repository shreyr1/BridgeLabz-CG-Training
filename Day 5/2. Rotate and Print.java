import java.util.Scanner;
class Rotate_and_Print {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = sc.nextInt();
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int col = row + 1; col < 3; col++) {
                int temp = grid[row][col];
                grid[row][col] = grid[col][row];
                grid[col][row] = temp;
            }
        }
        for (int row = 0; row < 3; row++) {
            int left = 0;
            int right = 2;
            while (left < right) {
                int temp = grid[row][left];
                grid[row][left] = grid[row][right];
                grid[row][right] = temp;
                left++;
                right--;
            }
        }
        System.out.println("Rotated 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
}
