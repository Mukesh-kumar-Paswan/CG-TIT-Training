import java.util.Scanner;

public class Angle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double h = sc.nextDouble();
        double m = sc.nextDouble();

        double hours = (h % 12) * 30 + m * 0.5;
        double minute = m * 6;

        double smallAngle = hours - minute;

        if (smallAngle < 0) {
            smallAngle = -1 * smallAngle;
        }

        if (smallAngle > 180) {
            smallAngle = 360 - smallAngle;
        }

        System.out.println(smallAngle);

        sc.close();
    }
}