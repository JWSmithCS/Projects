import java.util.Scanner;

public class ComboMenu {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final double TAX_RATE = 0.07; // 7% tax
        double grandTotal = 0.0;
        int orderNumber = 1;

        System.out.println("Welcome to the Combo Menu!");

        boolean ordering = true;
        while (ordering) {
            System.out.println("\nStarting Order #" + orderNumber + "...");
            double sandwichPrice = 0, friesPrice = 0, drinkPrice = 0, ketchupPrice = 0;
            String sandwich = "none", fries = "none", drink = "none";
            int ketchupPackets = 0;

            // --- Sandwich ---
            if (getYesNo(in, "Would you like a sandwich? (y/n): ")) {
                System.out.println("Choose a sandwich:\n1. Tofu $5.75\n2. Chicken $5.25\n3. Beef $6.25");
                int choice = getChoice(in, 1, 3);
                switch (choice) {
                    case 1 -> { sandwich = "Tofu"; sandwichPrice = 5.75; }
                    case 2 -> { sandwich = "Chicken"; sandwichPrice = 5.25; }
                    case 3 -> { sandwich = "Beef"; sandwichPrice = 6.25; }
                }
            }

            // --- Fries ---
            if (getYesNo(in, "Would you like fries? (y/n): ")) {
                System.out.println("Choose a fries size:\n1. Small $1.00\n2. Medium $1.75\n3. Large $2.25");
                int choice = getChoice(in, 1, 3);
                switch (choice) {
                    case 1 -> { fries = "Small"; friesPrice = 1.00; }
                    case 2 -> { fries = "Medium"; friesPrice = 1.75; }
                    case 3 -> { fries = "Large"; friesPrice = 2.25; }
                }
            }

            // --- Drink ---
            if (getYesNo(in, "Would you like a drink? (y/n): ")) {
                System.out.println("Choose a drink size:\n1. Small $1.00\n2. Medium $1.50\n3. Large $2.00");
                int choice = getChoice(in, 1, 3);
                switch (choice) {
                    case 1 -> { drink = "Small"; drinkPrice = 1.00; }
                    case 2 -> { drink = "Medium"; drinkPrice = 1.50; }
                    case 3 -> {
                        drink = "Large";
                        drinkPrice = 2.00;
                        if (getYesNo(in, "Upgrade to child size for $0.38 more? (y/n): ")) {
                            drink = "Child Size";
                            drinkPrice += 0.38;
                        }
                    }
                }
            }

            // --- Ketchup Packets ---
            System.out.print("How many ketchup packets would you like? ($0.25 each): ");
            ketchupPackets = getPositiveInt(in);
            ketchupPrice = ketchupPackets * 0.25;

            // --- Discounts ---
            double subTotal = sandwichPrice + friesPrice + drinkPrice + ketchupPrice;
            if (!sandwich.equals("none") && !fries.equals("none") && !drink.equals("none")) {
                subTotal -= 1.00;
                System.out.println("Combo discount applied! (-$1.00)");
            }

            double tax = subTotal * TAX_RATE;
            double total = subTotal + tax;
            grandTotal += total;

            // --- Final Order Summary ---
            System.out.println("\n--- Order #" + orderNumber + " Summary ---");
            if (!sandwich.equals("none")) System.out.printf("%s Sandwich: $%.2f\n", sandwich, sandwichPrice);
            if (!fries.equals("none")) System.out.printf("%s Fries: $%.2f\n", fries, friesPrice);
            if (!drink.equals("none")) System.out.printf("%s Drink: $%.2f\n", drink, drinkPrice);
            if (ketchupPackets > 0) System.out.printf("%d Ketchup Packets: $%.2f\n", ketchupPackets, ketchupPrice);

            System.out.printf("Subtotal: $%.2f\n", subTotal);
            System.out.printf("Tax (7%%): $%.2f\n", tax);
            System.out.printf("Total: $%.2f\n", total);

            orderNumber++;
            ordering = getYesNo(in, "\nWould you like to place another order? (y/n): ");
        }

        System.out.printf("\nTotal for all orders: $%.2f\n", grandTotal);
        System.out.println("Thank you for ordering!");
        in.close();
    }

    // --- Helper Methods ---
    public static boolean getYesNo(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim().toLowerCase();
            if (input.equals("y")) return true;
            if (input.equals("n")) return false;
            System.out.println("Please enter 'y' or 'n'.");
        }
    }

    public static int getChoice(Scanner in, int min, int max) {
        while (true) {
            System.out.print("Enter choice (" + min + "-" + max + "): ");
            try {
                int choice = Integer.parseInt(in.nextLine());
                if (choice >= min && choice <= max) return choice;
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid choice, try again.");
        }
    }

    public static int getPositiveInt(Scanner in) {
        while (true) {
            try {
                int val = Integer.parseInt(in.nextLine());
                if (val >= 0) return val;
            } catch (NumberFormatException ignored) {}
            System.out.print("Please enter a positive whole number: ");
        }
    }
}
