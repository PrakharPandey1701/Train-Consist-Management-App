import java.util.LinkedList;

public class TrainApp {
    public static void main(String[] args) {
        // Step 1: Create a LinkedList for the consist (Models real train chaining)
        LinkedList<String> trainConsist = new LinkedList<>();

        // Step 2: Add initial bogies in order
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC Coach");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Train Formation: " + trainConsist);

        // Step 3: Insert a Pantry Car at position 2 (index-based insertion)
        // Position 2 usually sits between passenger coaches
        trainConsist.add(2, "Pantry Car");
        System.out.println("Updated Formation (Pantry Added): " + trainConsist);

        // Step 4: Remove the first and last bogie
        // Simulates unlinking the Engine at the station or removing the Guard coach
        String removedHead = trainConsist.removeFirst();
        String removedTail = trainConsist.removeLast();

        System.out.println("Maintenance: Decoupled " + removedHead + " and " + removedTail);

        // Step 5: Display the final ordered train consist
        System.out.println("\n--- Final Ordered Train Consist ---");
        int sequence = 1;
        for (String bogie : trainConsist) {
            System.out.println("Bogie " + sequence + ": " + bogie);
            sequence++;
        }
    }
}