import java.util.Scanner;

public class shopping_cart {

    public static void main(String[] args) {
        String itemName;
        int quantity;
        double pricePerItem;
        double totalPrice;

        System.out.println("Welcome to the Shopping Cart!");
        System.out.print("Please enter the item name: ");
        
        Scanner scanner = new Scanner(System.in);
        itemName = scanner.nextLine();

        System.out.print("Please enter the quantity: ");
        quantity = scanner.nextInt();

        System.out.print("Please enter the price per item: ");
        pricePerItem = scanner.nextDouble();

        totalPrice = quantity * pricePerItem;
        System.out.println("The total price for " + itemName + " is: $" + totalPrice);

        scanner.close();
    }
}