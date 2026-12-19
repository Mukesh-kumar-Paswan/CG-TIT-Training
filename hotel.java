import java.util.Scanner;

public class hotel {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        
        int rates = 0;
        char base = sc.next().charAt(0);
        int days = sc.nextInt();
        boolean peakSeason = sc.nextBoolean();
        boolean weekends = sc.nextBoolean();
        boolean breakfast = sc.nextBoolean();

        if(base == 'S') {
            rates = 2500;
        } else if (base == 'D') {
            rates = 4000;
        } else {
            rates = 7000;
        }

        double baseNumber = rates;

        if(peakSeason) {
            baseNumber = rates + (rates * 0.25);
        }
        
        if(weekends) {
            baseNumber = baseNumber + 500;
        }

        if(breakfast) {
            baseNumber = baseNumber + (350);
        }

        System.out.println("Nightly Rate : " + baseNumber);
        System.out.println(days+"-Night Total : " + baseNumber * days);
    }
}
