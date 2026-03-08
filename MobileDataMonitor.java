/**QUESTION 4*
Telecel, a well known mobile service provider needs a script to monitor a user's data consumption in real-time. You are required to write a Java program named *MobileDataMonitor* that simulates a declining data balance.

1. *Initial State:*
• Start the user with an initial balance of 20.0 GB.
• Initialize a variable to track the total data used across all sessions.

2. *The Monitoring Loop:*
• Use a while loop that continues to run as long as the data balance is greater than zero.
• Inside the loop, prompt the user to enter the amount of data used in the current session.

3. *Input Validation & Processing:*
• If the user enters a negative value, display an error message and skip the rest of the loop logic (using the continue keyword) to ask for input again.
• Subtract the valid usage from the current balance and add it to the total usage.

4. *Status Alerts:*
Implement the following notification system based on the remaining balance:
• Balance > 5 GB: "Data balance is sufficient."
• Balance between 1 GB and 5 GB: "Warning: Data balance is low."
• Balance between 0 GB and 1 GB: "Critical: Data almost exhausted."
• Balance  <= 0 GB: "Data exhausted. Internet disconnected."

5. *Final Summary:*
• Once the loop terminates, display the total data used and the final balance (formatted to 2 decimal places). */






import java.util.Scanner;

public class MobileDataMonitor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double dataBalance = 20.0;   // Initial balance
        double totalDataUsed = 0.0;  // Tracks total usage

        System.out.println("=== TELECEL MOBILE DATA MONITOR ===");
        System.out.printf("Starting Data Balance: %.2f GB\n", dataBalance);

        while (dataBalance > 0) {

            System.out.print("\nEnter data used this session (GB): ");
            double usage = scanner.nextDouble();

            // Validation: Negative input
            if (usage < 0) {
                System.out.println("Error: Data usage cannot be negative.");
                continue; // Skip rest of loop and ask again
            }

            // Process valid usage
            dataBalance -= usage;
            totalDataUsed += usage;

            // Status Alerts
            if (dataBalance > 5) {
                System.out.println("Data balance is sufficient.");
            } 
            else if (dataBalance > 1 && dataBalance <= 5) {
                System.out.println("Warning: Data balance is low.");
            } 
            else if (dataBalance > 0 && dataBalance <= 1) {
                System.out.println("Critical: Data almost exhausted.");
            } 
            else {
                System.out.println("Data exhausted. Internet disconnected.");
            }

            System.out.printf("Remaining Balance: %.2f GB\n", dataBalance);
        }

        // Final Summary
        System.out.println("\n=== FINAL SUMMARY ===");
        System.out.printf("Total Data Used: %.2f GB\n", totalDataUsed);
        System.out.printf("Final Balance: %.2f GB\n", dataBalance);

        scanner.close();
    }
}
