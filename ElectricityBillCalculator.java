/**QUESTION 1*
A local utility company requires a Java program to help residents estimate their electricity bills based on individual appliance usage. You are tasked with developing the *ElectricityBillCalculator* class.

1. *Constants & Inputs:*
• Define a constant COST_PER_KWH with a value of 0.20.
• Prompt the user to input the total number of appliances (n).
• Use a for loop to collect the consumption (kWh) for each of the n appliances.

2. *Conditional Logic (The Surcharge)*:
• Calculate the base cost for each appliance.
• If an appliance's consumption exceeds 100 kWh, apply a 15% surcharge to its calculated cost.

3. *Data Accumulation & Output:*
• For every appliance, print a detailed line showing the appliance number, the kWh used, and the final cost (clearly flagging if a surcharge was applied).
• Maintain a running total for both Total Consumption and Total Cost.
• Display the final totals after the loop finishes, formatted to 2 decimal places. */


import java.util.Scanner;

public class ElectricityBillCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final double COST_PER_KWH = 0.20;
        final double SURCHARGE_RATE = 0.15;

        double totalConsumption = 0.0;
        double totalCost = 0.0;

        System.out.print("Enter total number of appliances: ");
        int n = scanner.nextInt();

        System.out.println("\n=== ELECTRICITY BILL DETAILS ===\n");

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter kWh used by appliance " + i + ": ");
            double consumption = scanner.nextDouble();

            double baseCost = consumption * COST_PER_KWH;
            double finalCost = baseCost;
            boolean surchargeApplied = false;

            // Apply surcharge if consumption exceeds 100 kWh
            if (consumption > 100) {
                finalCost += baseCost * SURCHARGE_RATE;
                surchargeApplied = true;
            }

            totalConsumption += consumption;
            totalCost += finalCost;

            // Print detailed line
            if (surchargeApplied) {
                System.out.printf("Appliance %d: %.2f kWh | Cost: $%.2f (15%% surcharge applied)\n",
                        i, consumption, finalCost);
            } else {
                System.out.printf("Appliance %d: %.2f kWh | Cost: $%.2f\n",
                        i, consumption, finalCost);
            }
        }

        // Final Totals
        System.out.println("\n=== FINAL SUMMARY ===");
        System.out.printf("Total Consumption: %.2f kWh\n", totalConsumption);
        System.out.printf("Total Cost: $%.2f\n", totalCost);

        scanner.close();
    }
}
