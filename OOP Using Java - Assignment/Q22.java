interface Payroll {
    double calculateSalary();
    double calculateTax();
    double calculateNetSalary();
    void displayDetails();
}

class PermanentEmployee implements Payroll {
    private final String name;
    private final double basicSalary;
    private final double allowance;

    public PermanentEmployee(String name, double basicSalary, double allowance) {
        this.name = name;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + allowance;
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * 0.10;
    }

    @Override
    public double calculateNetSalary() {
        return calculateSalary() - calculateTax();
    }

    @Override
    public void displayDetails() {
        System.out.println("Permanent Employee: " + name);
        System.out.printf("  Gross Salary: %.2f | Tax: %.2f | Net Salary: %.2f%n",
                calculateSalary(), calculateTax(), calculateNetSalary());
    }
}

class ContractEmployee implements Payroll {
    private final String name;
    private final double contractAmount;

    public ContractEmployee(String name, double contractAmount) {
        this.name = name;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculateSalary() {
        return contractAmount;
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * 0.05;
    }

    @Override
    public double calculateNetSalary() {
        return calculateSalary() - calculateTax();
    }

    @Override
    public void displayDetails() {
        System.out.println("Contract Employee: " + name);
        System.out.printf("  Gross Salary: %.2f | Tax: %.2f | Net Salary: %.2f%n",
                calculateSalary(), calculateTax(), calculateNetSalary());
    }
}

class PartTimeEmployee implements Payroll {
    private final String name;
    private final int hoursWorked;
    private final double hourlyRate;

    public PartTimeEmployee(String name, int hoursWorked, double hourlyRate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * 0.02;
    }

    @Override
    public double calculateNetSalary() {
        return calculateSalary() - calculateTax();
    }

    @Override
    public void displayDetails() {
        System.out.println("Part-Time Employee: " + name);
        System.out.printf("  Gross Salary: %.2f | Tax: %.2f | Net Salary: %.2f%n",
                calculateSalary(), calculateTax(), calculateNetSalary());
    }
}

public class Q22 {
    public static void main(String[] args) {
        Payroll[] employees = {
            new PermanentEmployee("Rahul Patel", 50000, 10000),
            new ContractEmployee("Anita Shah", 35000),
            new PartTimeEmployee("Vikas Mehta", 80, 250)
        };

        System.out.println("--- Employee Payroll System ---");
        for (Payroll emp : employees) {
            emp.displayDetails();
        }
    }
}
