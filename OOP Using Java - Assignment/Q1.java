import java.util.Scanner;

class Sum {
    private int number;

    public void acceptNumber(int number) {
        this.number = number;
    }

    public int calculateDigitSum() {
        int temp = Math.abs(number);
        int sum = 0;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return sum;
    }

    public void display() {
        System.out.println("Sum of digits of " + number + " = " + calculateDigitSum());
    }
}

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Sum obj = new Sum();
        obj.acceptNumber(num);
        obj.display();
        sc.close();
    }
}
