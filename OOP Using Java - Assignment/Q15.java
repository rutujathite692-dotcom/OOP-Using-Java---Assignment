import java.util.Scanner;

class Distance {
    int feet;
    double inches;

    public Distance() {
        this.feet = 0;
        this.inches = 0.0;
    }

    public Distance(int feet, double inches) {
        this.feet = feet;
        this.inches = inches;
    }

    public void getValue(Scanner sc) {
        System.out.print("Enter feet: ");
        feet = sc.nextInt();
        System.out.print("Enter inches: ");
        inches = sc.nextDouble();
    }

    public void showDistance() {
        System.out.println("Distance: " + feet + " feet " + inches + " inches");
    }

    public double convertCenti() {
        return (feet * 12 + inches) * 2.54;
    }

    public void display() {
        showDistance();
        System.out.printf("Distance in centimeters: %.2f cm%n", convertCenti());
    }
}

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Distance d1 = new Distance(5, 8.5);
        System.out.println("Object 1 (initialized via constructor):");
        d1.display();

        Distance d2 = new Distance();
        System.out.println("\nEnter values for Object 2:");
        d2.getValue(sc);
        d2.display();

        sc.close();
    }
}
