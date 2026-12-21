import java.util.Scanner;

public class WaterSupply {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        double usage = sc.nextDouble();
        double usageCharge = 0;

        if(usage <= 20) {
            usageCharge = usage *  15;
        } else if (usage <= 50) {
            usageCharge = (20 * 15) + (usage - 20) * 28;
        } else if (usage > 50) {
            usageCharge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        double rebate = 0;
        double levi = 0;

        if(usage < 15) {
            rebate = 100;
        } else if (usage > 60) {
            levi = usageCharge * 0.12;
        }

        double total = Math.max(0, usageCharge + levi - rebate);

        System.out.println("Usage charge : " + usageCharge);
        System.out.println("levi :" + levi);
        System.out.println("rebate " + rebate);
        System.out.println("Total : " + total);

        sc.close();
    }
}
