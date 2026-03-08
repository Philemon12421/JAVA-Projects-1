/**QUESTION 3*
A logistics company tracks the daily fuel consumption of a single vehicle over a one-week period. You are required to write a Java program named *FuelConsumptionAnalysis* to process this data.

1. *Data Setup:*
• Initialize an array of doubles named fuelConsumption with the following values: {12.5, 22.0, 8.4, 18.6, 25.3, 9.8, 15.0}.

2. *Iterative Requirements (Strict Restriction):*
• You must use a while loop to traverse the array.
• Ensure you manually manage the index pointer to avoid an ArrayIndexOutOfBoundsException.

3. *Classification Logic:*
For each day, categorize the fuel usage based on these thresholds:
• High: > 20 liters
• Normal: 10 to 20 liters (inclusive)
• Low: < 10 liters

4. *Calculations & Aggregations:*
• Calculate the Total and Average fuel consumption for the week.
• Maintain a count for each category (High, Normal, Low).
• Find the peak consumption day (both the day number and the amount).

5. *Output Formatting:*
• Print a line-by-line report for each day.
• Use printf to ensure all fuel values and averages are displayed to 2 decimal places. */



public class FuelConsumptionAnalysis {

    public static void main(String[] args) {

        // 1. Data Setup
        double[] fuelConsumption = {12.5, 22.0, 8.4, 18.6, 25.3, 9.8, 15.0};

        int index = 0;   // Manual index pointer
        double total = 0.0;

        int highCount = 0;
        int normalCount = 0;
        int lowCount = 0;

        double peakConsumption = fuelConsumption[0];
        int peakDay = 1;

        System.out.println("=== WEEKLY FUEL CONSUMPTION REPORT ===\n");

        // 2. While Loop Traversal
        while (index < fuelConsumption.length) {

            double current = fuelConsumption[index];

            // Add to total
            total += current;

            // 3. Classification Logic
            String category;

            if (current > 20) {
                category = "High";
                highCount++;
            } 
            else if (current >= 10 && current <= 20) {
                category = "Normal";
                normalCount++;
            } 
            else {
                category = "Low";
                lowCount++;
            }

            // 4. Peak Tracking
            if (current > peakConsumption) {
                peakConsumption = current;
                peakDay = index + 1;  // Day number (1-based)
            }

            // 5. Line-by-line Report
            System.out.printf("Day %d: %.2f liters - %s\n",
                    index + 1, current, category);

            index++; // manually increment index
        }

        double average = total / fuelConsumption.length;

        // Final Summary
        System.out.println("\n=== WEEKLY SUMMARY ===");
        System.out.printf("Total Consumption: %.2f liters\n", total);
        System.out.printf("Average Consumption: %.2f liters\n", average);
        System.out.printf("High Usage Days: %d\n", highCount);
        System.out.printf("Normal Usage Days: %d\n", normalCount);
        System.out.printf("Low Usage Days: %d\n", lowCount);
        System.out.printf("Peak Consumption: Day %d with %.2f liters\n",
                peakDay, peakConsumption);
    }
}
