import java.util.Arrays;
import java.util.Scanner;

public class TrainConsistManagementApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of bogies: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String[] bogieNames = new String[n];

        System.out.println("Enter bogie type names:");
        for (int i = 0; i < n; i++) {
            bogieNames[i] = scanner.nextLine();
        }

        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(bogieNames));

        // Using built-in sorting
        Arrays.sort(bogieNames);

        System.out.println("After Sorting (Alphabetical Order):");
        System.out.println(Arrays.toString(bogieNames));

        scanner.close();
    }
}