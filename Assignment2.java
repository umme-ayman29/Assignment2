import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {

        Scanner at = new Scanner(System.in);

        System.out.println("--- Welcome to BaseCase Shop ---");

        // Step 1: Number of items
        System.out.print("How many items do you want to purchase? ");
        int itemCount = at.nextInt();
        at.nextLine();

        
        if (itemCount > 5) {
            System.out.println("Maximum 5 items allowed.");
            itemCount = 5;
        }

      
        String[] productNames = new String[itemCount];
        double[] prices = new double[itemCount];
        int[] quantities = new int[itemCount];

        double subtotal = 0;

        
        for (int i = 0; i < itemCount; i++) {

            System.out.println("\nEnter Product " + (i + 1) + " Details");

            System.out.print("Enter Product Name: ");
            productNames[i] = at.nextLine();

            System.out.print("Enter Price: ");
            prices[i] = at.nextDouble();

           
            if (prices[i] <= 0) {
                System.out.println("Invalid price! Skipping this item.");
                at.nextLine();
                continue;
            }

            System.out.print("Enter Quantity: ");
            quantities[i] = at.nextInt();
            at.nextLine();

            
            if (quantities[i] <= 0) {
                System.out.println("Invalid quantity! Skipping this item.");
                continue;
            }

            
            double itemTotal = prices[i] * quantities[i];
            subtotal += itemTotal;
        }

        
        double discount;

        if (subtotal > 100) {
            discount = subtotal * 0.20;
        } else if (subtotal > 50) {
            discount = subtotal * 0.10;
        } else {
            discount = subtotal * 0.05;
        }

        
        double deliveryFee = (subtotal < 50) ? 10 : 0;

        
        double finalTotal = subtotal - discount + deliveryFee;

        
        System.out.println("\n*****");
        System.out.println("\n--- Final Receipt ---");

        for (int i = 0; i < itemCount; i++) {

            
            if (prices[i] <= 0 || quantities[i] <= 0) {
                continue;
            }

            double itemTotal = prices[i] * quantities[i];

            System.out.println(
                "Item " + (i + 1) + ": "
                + productNames[i]
                + " - "
                + quantities[i]
                + " x "
                + (int) prices[i]
                + " = "
                + (int) itemTotal
            );
        }

        
        System.out.println("\nSubtotal: " + (int) subtotal);
        System.out.println("Discount Applied: " + (int) discount);
        System.out.println("Delivery Fee: " + (int) deliveryFee);
        System.out.println("Final Total: " + (int) finalTotal);

        
    }
}