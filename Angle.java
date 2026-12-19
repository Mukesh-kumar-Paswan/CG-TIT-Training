import java.util.Scanner;

public class Angle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int h = sc.nextInt();
        int m = sc.nextInt();

        double a = (h % 12) * 30 + m * 0.5;
        double b = m * 6;

        double c = a - b;

        if (c < 0) {
            c = -c;
        }

        if (c > 180) {
            c = 360 - c;
        }

        System.out.println(c);

        sc.close();
    }
}