import java.util.Scanner;

class Circle {
    final double pi = 3.14159;
    double r;
    double a;

    public void setRadius(double r) {
        this.r = r;
    }

    public void cal_area() {
        a = pi * r * r;
    }

    public void display() {
        System.out.printf("Radius: %.2f%n", r);
        System.out.printf("Area of Circle: %.4f%n", a);
    }
}

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        Circle c = new Circle();
        c.setRadius(radius);
        c.cal_area();
        c.display();
        sc.close();
    }
}
