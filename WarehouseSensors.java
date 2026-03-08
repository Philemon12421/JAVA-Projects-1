/*
*QUESTION 2 for you*
A refrigerated warehouse has 8 sensors. Write a program in Java to calculate the average temperature, ignore any sensor reading that is above 10°C, as those are considered "Sensor Errors."

1. *Setup:*
• Create an array of 8 temperatures: {2.5, 3.0, 15.0, 4.2, -1.0, 22.0, 3.8, 5.0}.
• Initialize double sum = 0.0.
• Initialize int validSensorCount = 0.

2. *The Loop:*
• Use a for loop to iterate through the array.

3. *The Logic (The Filtering):*
• For each temperature, check if it is less than or equal to 10.0.
• If valid:
• Add the temperature to the sum.
• Add 1 to validSensorCount.
• If invalid (above 10.0):
• Print: "Sensor [i]: [temp]C - ERROR: Reading Ignored".

4. *Final Summary:*
• After the loop, calculate the Average of Valid Sensors (Sum / validSensorCount).
• Print the Total Valid Sensors Found.
• Print the Final Average Temperature. */

public class WarehouseSensors {
    public static void main(String[] args) {

        // Setup
        double[] temperatures = {2.5, 3.0, 15.0, 4.2, -1.0, 22.0, 3.8, 5.0};
        double sum = 0.0;
        int validSensorCount = 0;

        // Loop through sensors
        for (int i = 0; i < temperatures.length; i++) {

            double temp = temperatures[i];

            // Filtering logic
            if (temp <= 10.0) {
                sum += temp;
                validSensorCount++;
            } else {
                System.out.printf("Sensor %d: %.1fC - ERROR: Reading Ignored\n", i, temp);
            }
        }

        // Final summary
        if (validSensorCount > 0) {
            double average = sum / validSensorCount;

            System.out.println("\nTotal Valid Sensors Found: " + validSensorCount);
            System.out.printf("Final Average Temperature: %.2fC\n", average);
        } else {
            System.out.println("No valid sensor readings found.");
        }
    }
}
