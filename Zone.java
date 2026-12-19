
import java.util.Scanner;

public class Zone {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();

        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();

        double rate = 0;

        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        }

        double base = weight * rate;

        double heavy = 0;

        if (weight > 50) {
            heavy = base * 0.10;
        }

        double hazard = 0;

        if (hazardous) {
            hazard = 500;
        }

        double total = base + heavy + hazard;

        if (priority) {
            total = total * 1.25;
        }

        System.out.println("Base Charge " + base);
        System.out.println("Heavy Fee " + heavy);
        System.out.println("Hazard " + hazard);
        System.out.println("Priority " + total);

        sc.close();
    }
}