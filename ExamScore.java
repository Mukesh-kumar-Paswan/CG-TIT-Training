import java.util.Scanner;

public class ExamScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double average = (m1 + m2 + m3);
        double percentage = average / 3;
        double score = percentage / 10;

        System.out.println("Percentage : " + percentage + "%");
        System.out.println("Score : " + score + "/10");

        if (m1 < 40 || m2 < 40 || m3 < 40 || score < 4.0) {
            System.out.println("Standing : Fail");
        }

        else if (m1 > 50 && m2 > 50 && m3 > 50 && score >= 8.5) {
            System.out.println("Standing : First Division with Distinction");
        }

        else if (score >= 6.0) {
            System.out.println("Standing : First Division");
        }

        else if (score >= 4.0) {
            System.out.println("Standing : Pass");
        }
    }
}
