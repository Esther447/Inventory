import java.util.ArrayList;
import java.util.Scanner;

class Item {
    int id;
    String name;
    double price;
    String category;

    public Item(int id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public void printItem() {
        System.out.println("ID: " + id + ", Name: " + name +
                ", Price: $" + price + ", Category: " + category);
    }
}

public class Item {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Item> inventory = new ArrayList<>();

        // Sample items (you can also add from user input if needed)
        inventory.add(new Item(1, "Laptop", 850.00, "Electronics"));
        inventory.add(new Item(2, "Phone", 600.00, "Electronics"));
        inventory.add(new Item(3, "Shoes", 120.00, "Clothing"));
        inventory.add(new Item(4, "Watch", 250.00, "Accessories"));

        while (true) {
            System.out.println("\nInventory Menu:");
            System.out.println("1. Print all items");
            System.out.println("2. Find most expensive item");
            System.out.println("3. Remove item by ID");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAll Items:");
                    for (Item item : inventory) {
                        item.printItem();
                    }
                    break;

                case 2:
                    if (inventory.isEmpty()) {
                        System.out.println("Inventory is empty.");
                    } else {
                        Item expensive = inventory.get(0);
                        for (Item item : inventory) {
                            if (item.price > expensive.price) {
                                expensive = item;
                            }
                        }
                        System.out.println("\nMost Expensive Item:");
                        expensive.printItem();
                    }
                    break;

                case 3:
                    System.out.print("Enter ID of item to remove: ");
                    int idToRemove = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < inventory.size(); i++) {
                        if (inventory.get(i).id == idToRemove) {
                            inventory.remove(i);
                            found = true;
                            System.out.println("Item removed.");
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Item with ID " + idToRemove + " not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
