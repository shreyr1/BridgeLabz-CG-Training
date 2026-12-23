import java.util.Scanner;
class Saddle_Point {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = sc.nextInt();
            }
        }
        boolean found = false;
        for (int row = 0; row < 3 && !found; row++) {
            int minCol = 0;
            for (int col = 1; col < 3; col++) {
                if (grid[row][col] < grid[row][minCol]) {
                    minCol = col;
                }
            }
            boolean isColumnMaximum = true;
            for (int otherRow = 0; otherRow < 3; otherRow++) {
                if (grid[otherRow][minCol] > grid[row][minCol]) {
                    isColumnMaximum = false;
                    break;
                }
            }
            if (isColumnMaximum) {
                System.out.printf("Saddle Point: %d at (Row %d, Col %d)%n",
                        grid[row][minCol], row + 1, minCol + 1);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}
