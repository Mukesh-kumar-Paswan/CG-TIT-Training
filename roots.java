import java.util.Scanner;

public class roots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Here a is 0");
            return;
        }

        double discriminant = b * b - 4 * a * c;

        if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.println("Same root : " + root);
        } else if (discriminant > 0) {
            double discriminant1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double discriminant2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Two real roots : " + discriminant1 + " " + discriminant2);
        } else {
            System.out.println("No Real Roots");
        }

    }
}
