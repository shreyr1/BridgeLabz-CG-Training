import java.util.Scanner;
class Zero_Out {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        boolean[] zeroRows = new boolean[3];
        boolean[] zeroColumns = new boolean[3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = sc.nextInt();
                if (grid[row][col] == 0) {
                    zeroRows[row] = true;
                    zeroColumns[col] = true;
                }
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (zeroRows[row] || zeroColumns[col]) {
                    grid[row][col] = 0;
                }
            }
        }
        for (int[] row : grid) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
}
