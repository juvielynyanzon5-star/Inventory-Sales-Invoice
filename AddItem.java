import java.util.ArrayList;
import java.util.Scanner;

public class AddItem {

    static ArrayList<Item> inventory = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void addItem() {

        System.out.println("\n===== ADD ITEM =====");

        System.out.print("Enter Item ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Item Name: ");
        String name = input.nextLine();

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
        System.out.println("Item Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Price: %.2f%n", price);
    }

    public static void main(String[] args) {
        addItem();
    }

    static class Item {

        int id;
        String name;
        int quantity;
        double price;

        public Item(int id, String name,
                    int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }
}