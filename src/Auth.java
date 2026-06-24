import java.util.Scanner;

public class Auth {

    public static boolean login(Scanner sc) {

        System.out.println("===== ADMIN LOGIN =====");

        System.out.print("Username: ");
        String user = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        return user.equals("admin") && pass.equals("admin123");
    }
}