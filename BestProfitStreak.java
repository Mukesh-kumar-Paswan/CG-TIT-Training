import java.util.Scanner;

public class BestProfitStreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] profits = new int[n];

        for (int i = 0; i < n; i++) {
            profits[i] = sc.nextInt();
        }

        int currentSum = profits[0];
        int bestSum = profits[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.max(profits[i], currentSum + profits[i]);
            bestSum = Math.max(bestSum, currentSum);
        }

        System.out.println("Best Unbroken Streak Total: " + bestSum);

        sc.close();
    }
}