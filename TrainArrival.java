import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int min = sc.nextInt();
        
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60) + min + duration;

        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrHour = remainingMinutes / 60;
        int arrMin = remainingMinutes % 60;

        String hh = "" + arrHour;
        String mm = "" + arrMin;

        if (daysAhead > 0) {
            System.out.println("Arrival Time: " + hh + ":" + mm + " (+" + daysAhead + " day)");
        } else {
            System.out.println("Arrival Time: " + hh + ":" + mm);
        }

        sc.close();
    }
}