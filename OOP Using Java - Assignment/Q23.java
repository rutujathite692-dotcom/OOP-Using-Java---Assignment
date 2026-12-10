import java.util.Scanner;

public class Q23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30, 40, 50};

        try {
            System.out.print("Enter first number: ");
            int a = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter second number: ");
            int b = Integer.parseInt(sc.nextLine().trim());

            int divisionResult = a / b;
            System.out.println("Division result (" + a + " / " + b + "): " + divisionResult);

            System.out.print("Enter array index (0 to " + (arr.length - 1) + "): ");
            int index = Integer.parseInt(sc.nextLine().trim());

            System.out.println("Element at index " + index + ": " + arr[index]);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Please enter valid integer values.");
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Index must be between 0 and " + (arr.length - 1) + ".");
        } finally {
            sc.close();
            System.out.println("Program execution completed.");
        }
    }
}
