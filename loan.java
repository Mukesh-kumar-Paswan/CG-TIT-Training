import java.util.Scanner;

public class loan {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        double credit = sc.nextDouble();
        double income = sc.nextDouble();
        double depth = sc.nextDouble();

        if(credit < 600 ) {
            System.out.println("rejected");
        } else if (credit >= 750 && depth <= 40) {
            System.out.println("Approved Prime 9.0%");
        } else if (credit < 750 && depth <= 35 && income >= 400000) {
            System.out.println("Approved Standard (11.5)");
        } else {
            System.out.println("Approved Manual Review");
        }
        sc.close();
    }
}
