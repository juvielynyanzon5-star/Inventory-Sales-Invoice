import java.util.ArrayList;
import java.util.Scanner;

public class AddItem {

    public static ArrayList<Item> inventory = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void addItem() {

        System.out.println("\n===== ADD ITEM =====");

        System.out.print("Enter Item ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (Item item : inventory) {
            if (item.getId() == id) {
                System.out.println("Item ID already exists!");
                return;
            }
        }

        System.out.print("Enter Item Name: ");
        String name = input.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Item name cannot be empty!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();

        System.out.print("Enter Price: ");
        double price = input.nextDouble();

        if (quantity < 0 || price < 0) {
            System.out.println("Invalid quantity or price!");
            return;
        }

        Item newItem = new Item(id, name, quantity, price);
        inventory.add(newItem);

        System.out.println("\nItem added successfully!");
        System.out.println("Item ID: " + id);
        System.out.println("Item Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Price: %.2f%n", price);
    }
}