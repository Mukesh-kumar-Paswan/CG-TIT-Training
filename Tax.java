import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        double tax = 0;

        if (income <= 300000) {
            tax = 0;
        } else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income <= 1200000) {
            double threetoseven = 400000 * 0.05;
            tax = threetoseven + (income - 700000) * 0.10;
        } else {
            double seventotwelve = 500000 * 0.10;
            tax = seventotwelve + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netTakeHome = income - totalTax;

        System.out.println(tax);
        System.out.println(cess);
        System.out.println(totalTax);
        System.out.println(netTakeHome);
        sc.close();
    }
}