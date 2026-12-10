import java.util.Scanner;

class NoBallException extends Exception {
    public NoBallException(String message) {
        super(message);
    }
}

public class Q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalRuns = 0;
        int legalBalls = 0;

        System.out.println("Enter runs scored in one over (enter -1 for No Ball):");
        while (legalBalls < 6) {
            System.out.print("Ball " + (legalBalls + 1) + ": ");
            int run = sc.nextInt();

            try {
                if (run == -1) {
                    throw new NoBallException("NoBallException: Umpire declared No Ball! +1 extra run added.");
                } else if (run < -1) {
                    System.out.println("Invalid run value. Please enter >= 0 or -1 for No Ball.");
                    continue;
                }
                totalRuns += run;
                legalBalls++;
            } catch (NoBallException e) {
                System.out.println(e.getMessage());
                totalRuns += 1;
            }
        }

        System.out.println("Total runs scored in the over: " + totalRuns);
        sc.close();
    }
}
