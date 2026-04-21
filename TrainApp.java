import java.util.Scanner;

public class TrainConsistManagementApp {

    // Method to perform search with validation
    public static boolean searchBogie(String[] bogieIds, String key) {

        // 🔴 Fail-Fast Validation
        if (bogieIds == null || bogieIds.length == 0) {
            throw new IllegalStateException("Cannot perform search: No bogies available in the train.");
        }

        // Linear Search (can reuse UC18 logic)
        for (String id : bogieIds) {
            if (id.equals(key)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of bogies: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String[] bogieIds = new String[n];

        if (n > 0) {
            System.out.println("Enter bogie IDs:");
            for (int i = 0; i < n; i++) {
                bogieIds[i] = scanner.nextLine();
            }
        }

        System.out.print("Enter bogie ID to search: ");
        String searchKey = scanner.nextLine();

        try {
            boolean found = searchBogie(bogieIds, searchKey);

            if (found) {
                System.out.println("Bogie ID found.");
            } else {
                System.out.println("Bogie ID NOT found.");
            }

        } catch (IllegalStateException e) {
            // Meaningful error message to user
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}