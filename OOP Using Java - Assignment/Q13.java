import java.util.Scanner;

public class Q13 {
    public static void swap(int a, int b) {
        System.out.println("Before swapping (int)   : a = " + a + ", b = " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping  (int)   : a = " + a + ", b = " + b);
    }

    public static void swap(double a, double b) {
        System.out.println("Before swapping (double): a = " + a + ", b = " + b);
        double temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping  (double): a = " + a + ", b = " + b);
    }

    public static void swap(char a, char b) {
        System.out.println("Before swapping (char)  : a = " + a + ", b = " + b);
        char temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping  (char)  : a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two integers: ");
        int i1 = sc.nextInt();
        int i2 = sc.nextInt();
        swap(i1, i2);

        System.out.print("\nEnter two floating-point numbers: ");
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();
        swap(d1, d2);

        System.out.print("\nEnter two characters: ");
        char c1 = sc.next().charAt(0);
        char c2 = sc.next().charAt(0);
        swap(c1, c2);

        sc.close();
    }
}
