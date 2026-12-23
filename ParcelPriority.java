import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean fragile = sc.next().equalsIgnoreCase("Yes");
        boolean perishable = sc.next().equalsIgnoreCase("Yes");
        boolean express = sc.next().equalsIgnoreCase("Yes");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile) {
            score = score + 40;
        }
        if (perishable) {
            score = score + 50;
        }
        if (express) {
            score = score + 30;
        }
        if (distance > 200) {
            score = score + 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        sc.close();
    }
}