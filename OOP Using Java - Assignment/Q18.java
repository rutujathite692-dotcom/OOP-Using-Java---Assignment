import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Q18 {
    public static void main(String[] args) {
        try (BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter string to search in Myfile.txt: ");
            String target = console.readLine();

            if (target == null || target.isEmpty()) {
                System.out.println("Search string cannot be empty.");
                return;
            }

            int count = 0;
            try (BufferedReader fileReader = new BufferedReader(new FileReader("Myfile.txt"))) {
                String line;
                while ((line = fileReader.readLine()) != null) {
                    int idx = 0;
                    while ((idx = line.indexOf(target, idx)) != -1) {
                        count++;
                        idx += target.length();
                    }
                }
            }

            System.out.println("Total occurrences of \"" + target + "\" in Myfile.txt: " + count);
        } catch (IOException e) {
            System.out.println("File/Input error: " + e.getMessage());
        }
    }
}
