import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a five-digit number: ");
        int num = sc.nextInt();
        int absNum = Math.abs(num);

        if (absNum < 10000 || absNum > 99999) {
            System.out.println("Please enter a valid 5-digit number.");
        } else {
            int firstDigit = absNum / 10000;
            int lastDigit = absNum % 10;
            System.out.println("First digit: " + firstDigit);
            System.out.println("Last digit : " + lastDigit);
        }
        sc.close();
    }
}
