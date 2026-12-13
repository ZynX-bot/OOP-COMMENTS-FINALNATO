// CLASS: FoodItem
// SYSTEM ROLE: Represents one food in the menu (ID, name, price, stock, category).
// Main creates the food items once, and Customer and Staff use the same objects,
// so a stock change made by one side is seen by the other.
public class FoodItem {

    // stock = what customers can order now.
    // storageStock = extra supply (starts at 100) that staff can move into stock.
    private int foodId;
    private String foodName;
    private double price;
    private int stock;
    private int storageStock = 100;
    private String category;

    // Called by Main at startup to create the default menu.
    public FoodItem(int foodId, String foodName, double price, int stock, String category) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // Setter methods (available for editing food details).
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

    // Getter methods (used to display the menu and compute totals).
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

    public int getStorageStock() {
        return storageStock;
    }

    public String getCategory() {
        return category;
    }

    // STAFF FLOW: Manage Stock.
    // Moves the quantity from storage to available stock.
    // Returns false if the quantity is not allowed or storage is not enough.
    public boolean addStock(int quantity) {
        if (quantity > 0 && quantity <= 100 && quantity <= storageStock) {
            stock += quantity;
            storageStock -= quantity;
            return true;
        }

        return false;
    }

    // CUSTOMER FLOW: Order confirmation.
    // Stock is deducted only when the order is confirmed, not when added to cart.
    // Returns true if the quantity is valid and enough stock is available.
    public boolean reduceStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            return true;
        }

        return false;
    }

    // CUSTOMER FLOW: Adding to cart.
    // Only checks the stock. It does not change it.
    public boolean hasEnoughStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            return true;
        }

        return false;
    }

}