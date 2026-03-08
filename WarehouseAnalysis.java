/* */


public class WarehouseAnalysis {

    public static void main(String[] args) {

        // 1. Data Initialization
        double[] boxWeights = {12.5, 55.0, 45.0, 18.0, 22.5, 60.0, 30.0, 15.0, 50.0, 10.0};

        double totalWeight = 0.0;

        int heavyCount = 0;
        int mediumCount = 0;
        int lightCount = 0;

        double heaviestWeight = boxWeights[0];
        int heaviestPosition = 1;

        System.out.println("=== BOX CLASSIFICATION LIST ===\n");

        // 2. Classification Logic
        for (int i = 0; i < boxWeights.length; i++) {

            double weight = boxWeights[i];
            totalWeight += weight;

            String category;

            if (weight > 50) {
                category = "Heavy";
                heavyCount++;
            } 
            else if (weight >= 20 && weight <= 50) {
                category = "Medium";
                mediumCount++;
            } 
            else {
                category = "Light";
                lightCount++;
            }

            // Track heaviest box
            if (weight > heaviestWeight) {
                heaviestWeight = weight;
                heaviestPosition = i + 1; // Position starts from 1
            }

            System.out.printf("Box %d: %.2f kg - %s\n",
                    i + 1, weight, category);
        }

        // 3. Statistical Calculations
        double averageWeight = totalWeight / boxWeights.length;

        // 4. Summary Output
        System.out.println("\n=== SHIPMENT SUMMARY ===");
        System.out.printf("Total Weight: %.2f kg\n", totalWeight);
        System.out.printf("Average Weight: %.2f kg\n", averageWeight);
        System.out.printf("Heavy Boxes: %d\n", heavyCount);
        System.out.printf("Medium Boxes: %d\n", mediumCount);
        System.out.printf("Light Boxes: %d\n", lightCount);
        System.out.printf("Heaviest Box: Box %d with %.2f kg\n",
                heaviestPosition, heaviestWeight);
    }
}
