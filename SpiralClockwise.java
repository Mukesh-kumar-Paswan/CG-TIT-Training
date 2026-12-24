import java.util.*;

public class SpiralClockwise {

    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int left = 0;
        int right = 2;
        int bottom = 2;
        
        int[] result = new int[9];
        int index = 0;

        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                result[index++] = arr[top][col];
            }
            top++;

            for (int row = top; row <= bottom; row++) {
                result[index++] = arr[row][right];
            }
            right--;

            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result[index++] = arr[bottom][col];
                }
                bottom--;
            }

            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result[index++] = arr[row][left];
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + Arrays.toString(result));
        sc.close();
        
    }
}