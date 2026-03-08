/*QUESTION 6*
Develop a Java program named *KioskSystem* that simulates a fast-food ordering terminal. The program must allow for multiple items to be added to a cart before final checkout.

1. *Iterative Logic:*
• Implement a do-while loop to keep the terminal active until the user chooses to "Checkout" (Option 3).

2. *Item Pricing & Inventory:*
• Burger: $5.99
• Fries: $2.50
• The program should prompt the user for a quantity whenever an item is selected.

3. *Validation:*
• Use decision statements to handle the menu choices.
• Inside the Burger and Fries cases, ensure the user cannot enter a negative quantity. If they do, display an error and do not add to the total.

4. *Data Accumulation:*
• Track the Grand Total cost of all items.
• Track the Total Item Count (e.g., 2 burgers + 1 fries = 3 items).

5. *Output Requirements:*
• Provide feedback after every successful addition (e.g., "Added 2 Burgers to cart").
• Upon checkout, display the total number of items purchased and the final bill amount formatted to 2 decimal places.*/

import java.util.Scanner;

public class KioskSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final double BURGER_PRICE = 5.99;
        final double FRIES_PRICE = 2.50;

        double grandTotal = 0.0;
        int totalItemCount = 0;
        int choice;

        do {
            System.out.println("\n=== FAST FOOD KIOSK ===");
            System.out.println("1. Burger - $5.99");
            System.out.println("2. Fries  - $2.50");
            System.out.println("3. Checkout");
            System.out.print("Select an option: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter quantity of Burgers: ");
                    int burgerQty = scanner.nextInt();

                    if (burgerQty < 0) {
                        System.out.println("Error: Quantity cannot be negative.");
                    } else {
                        grandTotal += burgerQty * BURGER_PRICE;
                        totalItemCount += burgerQty;
                        System.out.println("Added " + burgerQty + " Burger(s) to cart.");
                    }
                    break;

                case 2:
                    System.out.print("Enter quantity of Fries: ");
                    int friesQty = scanner.nextInt();

                    if (friesQty < 0) {
                        System.out.println("Error: Quantity cannot be negative.");
                    } else {
                        grandTotal += friesQty * FRIES_PRICE;
                        totalItemCount += friesQty;
                        System.out.println("Added " + friesQty + " Fries to cart.");
                    }
                    break;

                case 3:
                    System.out.println("\n=== CHECKOUT ===");
                    System.out.println("Total Items Purchased: " + totalItemCount);
                    System.out.printf("Final Bill: $%.2f\n", grandTotal);
                    System.out.println("Thank you for your order!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while (choice != 3);

        scanner.close();
    }
}
