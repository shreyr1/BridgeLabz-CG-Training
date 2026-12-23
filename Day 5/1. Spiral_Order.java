import java.util.*;

class Spiral_Order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = sc.nextInt();
            }
        }
        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;
        List<Integer> spiralOrder = new ArrayList<>();
        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                spiralOrder.add(grid[top][col]);
            }
            top++;
            for (int row = top; row <= bottom; row++) {
                spiralOrder.add(grid[row][right]);
            }
            right--;
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    spiralOrder.add(grid[bottom][col]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    spiralOrder.add(grid[row][left]);
                }
                left++;
            }
        }
        System.out.println("Spiral Order: " + spiralOrder);
    }
}
