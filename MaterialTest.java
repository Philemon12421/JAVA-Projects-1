/**QUESTION 3 for you*
An engineering firm is testing the durability of a new building material. They apply pressure in cycles until the material reaches its "Failure Point." Write a program in Java that performs the following tasks:

1. *Variables:*
• double structuralIntegrity = 100.0 (Starting health of the material).
• int cycleCount = 0.
• final double FAILURE_THRESHOLD = 15.0 (The material is considered broken if it drops to this level).

2. *The Loop:*
• Use a while loop that runs as long as structuralIntegrity is greater than FAILURE_THRESHOLD.

3. *The Logic:*
• Input: Each cycle, ask the user: "Enter pressure force for Cycle [n]: ".
• Damage: Subtract the pressure force from the structuralIntegrity.
• The "Stress": If the pressure force entered is greater than 20.0, an extra 5.0 units of "fatigue damage" is automatically subtracted from the integrity.
• Tracking: Increment the cycleCount for every loop.

4. *Output:*
• After each cycle, print the remaining integrity.
• Once the loop ends, print: "Material Failure at Cycle [cycleCount]!".
• Print the Final Integrity Level. */

import java.util.Scanner;

public class MaterialTest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        double structuralIntegrity = 100.0;
        int cycleCount = 0;
        final double FAILURE_THRESHOLD = 15.0;

        // While loop
        while (structuralIntegrity > FAILURE_THRESHOLD) {

            System.out.print("Enter pressure force for Cycle " + (cycleCount + 1) + ": ");
            double pressureForce = input.nextDouble();

            // Apply pressure damage
            structuralIntegrity -= pressureForce;

            // Extra fatigue damage
            if (pressureForce > 20.0) {
                structuralIntegrity -= 5.0;
                System.out.println("High stress detected! Extra fatigue damage applied (-5.0).");
            }

            // Increment cycle count
            cycleCount++;

            // Print remaining integrity
            System.out.printf("Remaining Structural Integrity: %.2f\n\n", structuralIntegrity);
        }

        // Failure message
        System.out.println("Material Failure at Cycle " + cycleCount + "!");
        System.out.printf("Final Integrity Level: %.2f\n", structuralIntegrity);

        input.close();
    }
}
