import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double income = sc.nextDouble();
        double tax = 0;

        if (income <= 300000) {
            tax = 0;
        } else if (income > 300000 && income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income > 700000 && income <= 1200000) {
            tax = ((income - 700000) * 0.10) + 20000;
        } else if (income > 1200000) {
            tax = ((income - 1200000) * 0.15) + 50000 + 20000;
        }

        System.out.println("base tax : " + tax);
        System.out.println("cess : " + tax * 0.04);
        System.out.println("Total : " + (tax + tax * 0.04));
        System.out.println("home : " + (income - (tax + tax * 0.04)));

        sc.close();
    }
}