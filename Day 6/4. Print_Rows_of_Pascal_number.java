import java.util.Scanner;

class Print_Rows_of_Pascal_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int[][] triangle = new int[rows][];
        for (int row = 0; row < rows; row++) {
            triangle[row] = new int[row + 1];
            triangle[row][0] = 1;
            triangle[row][row] = 1;
            for (int col = 1; col < row; col++) {
                triangle[row][col] = triangle[row - 1][col - 1]
                        + triangle[row - 1][col];
            }
        }
        for (int[] row : triangle) {
            for (int col = 0; col < row.length; col++) {
                if (col > 0) {
                    System.out.print(" ");
                }
                System.out.print(row[col]);
            }
            System.out.println();
        }
    }
}
