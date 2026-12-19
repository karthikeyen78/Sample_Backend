import java.util.Scanner;

class WeakPasswordException extends Exception {
    public WeakPasswordException(String msg) {
        super(msg);
    }
}

public class PasswordCheck {
    
    static void validatePassword(String password) throws WeakPasswordException {

        if (password.length() < 8) {
            throw new WeakPasswordException("Password must be at least 8 characters long.");
        }
        System.out.println("Password accepted!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Create a password:");
        String pwd = sc.nextLine();

        try {
            validatePassword(pwd);
        } catch (WeakPasswordException e) {
            System.out.println("Validation Failed: " + e.getMessage());
        }
    }
}