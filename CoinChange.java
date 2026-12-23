import java.util.*;

public class CoinChange {

    public static void change(int amount) {

        int[] notes = { 500, 200, 100, 50, 20, 10, 5, 2, 1 };

        for (int i = 0; i < notes.length; i++) {
            int count = amount / notes[i];
            if (count > 0) {
                System.out.println(notes[i] + "x" + count);
            }
            amount %= notes[i];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int amount = sc.nextInt();
        int fare = sc.nextInt();
        amount -= fare;

        change(amount);

        sc.close();
    }
}