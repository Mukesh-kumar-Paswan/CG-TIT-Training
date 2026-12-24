import java.util.Scanner;

public class SaddlePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 3;
        int[][] grid = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // 3 7 8
        // 9 11 13
        // 15 16 17

        for (int i = 0; i < n; i++) {
            int rowMin = grid[i][0];
            int minCol = 0;

            for (int j = 1; j < n; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    minCol = j;
                }
            }

            boolean isColMax = true;
            for (int k = 0; k < n; k++) {
                if (grid[k][minCol] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin
                        + " | Position: Row " + (i + 1) + ", Column " + (minCol + 1));
            }
        }

        sc.close();
    }
}
