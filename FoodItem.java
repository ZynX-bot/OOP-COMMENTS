// Model/entity class representing a single menu item and its inventory state.
public class FoodItem {

    // Stores data (private fields enforce encapsulation so stock and pricing are controlled via methods).
    private int foodId;
    private String foodName;
    private double price;
    private int stock;
    private String category;

    // Constructor.
    // 5 parameters initialize all fields when a menu item is created.
    public FoodItem(int foodId, String foodName, double price, int stock, String category) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // Setter methods (allow controlled updates to item attributes).
    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // ===============

    // Getter methods (provide read access to private fields).
    public int getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    // Adding stock to a food item.
    // Returns true if quantity is greater than 0, add the input value then store
    // the updated value in stock variable. Else, return false.
    public boolean addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            return true;
        }

        return false;
    }

    // Reduce stock when there is a confirmed order.
    // Return true if the quantity is greater than 0 and is less than or equal to
    // the number of available stock. Else, return false.
    public boolean reduceStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            return true;
        }

        return false;
    }

    // Checks if the item has available stock.
    public boolean hasEnoughStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            return true;
        }

        return false;
    }

}