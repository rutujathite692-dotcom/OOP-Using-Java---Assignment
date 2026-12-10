import java.util.Scanner;

public class Q16 {
    interface CalculateResult {
        int calculateTotal();
        double calculatePercentage();
        String calculateGrade();
    }

    static class Student implements CalculateResult {
        private final String name;
        private final int[] marks;

        public Student(String name, int[] marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public int calculateTotal() {
            int total = 0;
            for (int m : marks) {
                total += m;
            }
            return total;
        }

        @Override
        public double calculatePercentage() {
            return (double) calculateTotal() / marks.length;
        }

        @Override
        public String calculateGrade() {
            double pct = calculatePercentage();
            if (pct >= 80) {
                return "A";
            } else if (pct >= 60) {
                return "B";
            } else if (pct >= 40) {
                return "C";
            } else {
                return "Fail";
            }
        }

        public void displayResult() {
            System.out.println("\n--- Student Result ---");
            System.out.println("Name       : " + name);
            System.out.println("Total Marks: " + calculateTotal());
            System.out.printf("Percentage : %.2f%%%n", calculatePercentage());
            System.out.println("Grade      : " + calculateGrade());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        Student student = new Student(name, marks);
        student.displayResult();
        sc.close();
    }
}
