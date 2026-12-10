import java.util.Scanner;

class Factorial {
    private int number;

    public void setNumber(int number) {
        this.number = number;
    }

    public long calculateFactorial() {
        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact *= i;
        }
        return fact;
    }

    public void display() {
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println("Factorial of " + number + " = " + calculateFactorial());
        }
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Factorial obj = new Factorial();
        obj.setNumber(num);
        obj.display();
        sc.close();
    }
}
