import java.util.*;

public class Thermostat {

    public static String summerSeason (int temp) {
        if(temp > 28) {
            return "Mode : High Cool";
        } else if (temp >= 23 || temp <=28) {
            return "Mode : Eco Cool";
        } else if (temp < 23) {
            return "Mode : Fan Only";
        } else {
            return "Wrong temperature";
        }

        
    }

    public static String winterSeason (int temp) {
        if(temp < 16) {
            return "Mode : High Heat";
        } else if (temp >= 16 || temp <=23) {
            return "Mode :  Eco Heat";
        } else if (temp > 22) {
            return "Mode :  Fan Only";
        } else {
            return "Wrong temperature";
        }
    }

    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);

        char season = sc.next().charAt(0);
        int temp = sc.nextInt();

        if(season == 'S') {
            System.out.println(summerSeason(temp));
        } else if (season == 'W') {
            System.out.println(winterSeason(temp));
        } else {
            System.out.println("please enter the input correctly");
        }

        sc.close();
    }
}
