import java.util.Scanner;

class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}

public class Q24 {
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "java123";

    public static void validateLogin(String username, String password) throws InvalidLoginException {
        if (!VALID_USER.equals(username) || !VALID_PASS.equals(password)) {
            throw new InvalidLoginException("Invalid username or password!");
        }
        System.out.println("Login successful! Welcome, " + username + ".");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            validateLogin(username, password);
        } catch (InvalidLoginException e) {
            System.out.println("Login Failed -> InvalidLoginException: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
