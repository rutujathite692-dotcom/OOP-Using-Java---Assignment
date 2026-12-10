import java.util.Scanner;

public class Q14 {
    static class Employee {
        String name;
        double basicSalary;

        public Employee(String name, double basicSalary) {
            this.name = name;
            this.basicSalary = basicSalary;
        }
    }

    static class Manager extends Employee {
        double bonus;

        public Manager(String name, double basicSalary, double bonus) {
            super(name, basicSalary);
            this.bonus = bonus;
        }

        public double calculateTotalSalary() {
            return basicSalary + bonus;
        }

        public void display() {
            System.out.println("\n--- Manager Salary Details ---");
            System.out.println("Name         : " + name);
            System.out.printf("Basic Salary : %.2f%n", basicSalary);
            System.out.printf("Bonus        : %.2f%n", bonus);
            System.out.printf("Total Salary : %.2f%n", calculateTotalSalary());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter manager name: ");
        String name = sc.nextLine();
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        Manager m = new Manager(name, basic, bonus);
        m.display();
        sc.close();
    }
}
