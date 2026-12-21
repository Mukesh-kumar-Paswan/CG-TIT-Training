import java.util.Scanner;

public class AccessRights {

    public static void Checker (int permission) {
        System.out.println("View: " + ((permission & 1) != 0 ? "Yes" : "No"));
        System.out.println("Edit: " + ((permission & 2) != 0 ? "Yes" : "No"));
        System.out.println("Delete: " + ((permission & 4) != 0 ? "Yes" : "No"));
    }

    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        int permission = sc.nextInt();

        if(permission < 0 || permission > 7) {
            System.out.println("Please try again");
        } else {
            Checker(permission);
        }

        sc.close();
    }

}













































    