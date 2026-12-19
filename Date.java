import java.util.*;
public class Date {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int daysInMonth = 31;

        if(month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else if (month == 2) {
            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            daysInMonth = isLeap ? 29 : 28;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.println("Next Date : " + day + ":" + month + ":" + year);
        sc.close();
    }
}
