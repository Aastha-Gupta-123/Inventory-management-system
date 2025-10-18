import java.io.Serializable;

public class Product implements Serializable {
    private int productId;
    private String productName;
    private String category;
    private int quantity;
    private double price;

     //Constructor
    public Product(int productId, String productName, String category, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    //getters and setters

    public int getProductId() 
    {
         return productId;
          }
    public void setProductId(int productId) { 
        this.productId = productId; 
        }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Product ID: " + productId +
               ", Name: " + productName +
               ", Category: " + category +
               ", Quantity: " + quantity +
               ", Price: ₹" + price;
    }

    // Convert object to a line in text file
    public String toFileString() {
       return String.format("%-5d %-20s %-15s %-10d %.2f", productId, productName, category, quantity, price);
    }

    // Convert line from text file back to object
   public static Product fromFileString(String line) {
    String[] parts = line.trim().split("\\s+");  
    return new Product(
        Integer.parseInt(parts[0]),
        parts[1],
        parts[2],
        Integer.parseInt(parts[3]),
        Double.parseDouble(parts[4])
    );
}

}
