// InventoryManager.java
import java.io.*;
import java.util.*;

public class InventoryManager {
    private static final String FILE_NAME = "products.txt";
    private static ArrayList<Product> productList = new ArrayList<>();

    public static void main(String[] args) {
        loadFromFile();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Delete Product");
            System.out.println("6. Save and Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear input

            if (choice == 1) {
                addProduct(sc);
            } else if (choice == 2) {
                viewAllProducts();
            } else if (choice == 3) {
                searchProduct(sc);
            } else if (choice == 4) {
                updateQuantity(sc);
            } else if (choice == 5) {
                deleteProduct(sc);
            } else if (choice == 6) {
                saveToFile();
                System.out.println("Data saved. Exiting...");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    private static void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                productList.add(Product.fromFileString(line));
            }
            System.out.println("Data loaded from file.");
        } catch (FileNotFoundException e) {
            System.out.println("No data file found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Product p : productList) {
                pw.println(p.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    private static void addProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Category: ");
        String category = sc.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        Product p = new Product(id, name, category, quantity, price);
        productList.add(p);
        System.out.println("Product added.");
    }

    private static void viewAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("No products found.");
        } else {
            for (Product p : productList) {
                System.out.println(p);
            }
        }
    }

    private static void searchProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Product p : productList) {
            if (p.getProductId() == id) {
                System.out.println(p);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    private static void updateQuantity(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Product p : productList) {
            if (p.getProductId() == id) {
                System.out.print("Enter new quantity: ");
                int qty = sc.nextInt();
                p.setQuantity(qty);
                System.out.println("Quantity updated.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    private static void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        boolean found = false;

        Iterator<Product> itr = productList.iterator();
        while (itr.hasNext()) {
            Product p = itr.next();
            if (p.getProductId() == id) {
                itr.remove();
                found = true;
                System.out.println("Product deleted.");
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }
}
