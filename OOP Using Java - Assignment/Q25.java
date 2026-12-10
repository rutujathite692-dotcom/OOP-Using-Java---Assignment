import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Q25 {
    static class Employee {
        int empId;
        String name;
        String department;
        double salary;

        public Employee(int empId, String name, String department, double salary) {
            this.empId = empId;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String toRecordString() {
            return empId + "," + name + "," + department + "," + salary + System.lineSeparator();
        }
    }

    public static void main(String[] args) {
        String filename = "employee_data.txt";
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of employees to store: ");
            int count = Integer.parseInt(sc.nextLine().trim());

            try (FileOutputStream fos = new FileOutputStream(filename)) {
                for (int i = 0; i < count; i++) {
                    System.out.println("\nEmployee " + (i + 1) + ":");
                    System.out.print("  ID        : ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("  Name      : ");
                    String name = sc.nextLine();
                    System.out.print("  Department: ");
                    String dept = sc.nextLine();
                    System.out.print("  Salary    : ");
                    double salary = Double.parseDouble(sc.nextLine().trim());

                    Employee emp = new Employee(id, name, dept, salary);
                    fos.write(emp.toRecordString().getBytes(StandardCharsets.UTF_8));
                }
                System.out.println("\nEmployee data successfully written to " + filename);
            }

            System.out.println("\n--- Retrieving Employee Data from " + filename + " ---");
            try (FileInputStream fis = new FileInputStream(filename)) {
                StringBuilder content = new StringBuilder();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    content.append(new String(buffer, 0, bytesRead, StandardCharsets.UTF_8));
                }

                String[] lines = content.toString().split("\\R");
                for (String line : lines) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] parts = line.split(",");
                    if (parts.length == 4) {
                        System.out.printf("ID: %s | Name: %s | Dept: %s | Salary: %s%n",
                                parts[0], parts[1], parts[2], parts[3]);
                    }
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Please enter valid numeric values for count, ID, or salary.");
        } catch (FileNotFoundException e) {
            System.out.println("File Error: Could not find or open file (" + e.getMessage() + ")");
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
