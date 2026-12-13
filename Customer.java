import java.util.ArrayList;

// CLASS: Customer (child class of User)
// SYSTEM ROLE: Handles the customer side and keeps the customer's own cart.
// FLOW: View food menu -> Add to cart -> View cart -> Confirm order (in Main).
public class Customer extends User {

    // foodCart and foodQuantities are parallel lists:
    // the same index refers to the same food and its quantity.
    private ArrayList<FoodItem> foodCart;
    private ArrayList<Integer> foodQuantities;
    private int customerId;

    // Called by Main after the customer enters a valid name.
    public Customer(int customerId, String userName) {
        super(userName);
        this.customerId = customerId;
        foodCart = new ArrayList<>();
        foodQuantities = new ArrayList<>();

    }

    // Shows the customer menu (overrides displayMenu() from User).
    @Override
    public void displayMenu() {
        System.out.println("========================================");
        System.out.println("       ===== CUSTOMER MENU =====");
        System.out.println("========================================");
        System.out.println("[1] View Food Menu");
        System.out.println("[2] View Cart");
        System.out.println("[3] Remove Item from Cart");
        System.out.println("[4] Clear Cart");
        System.out.println("[5] Check Order Status");
        System.out.println("[6] Return to Main Menu");
    }

    // Returns the ID used to find this customer's orders.
    public int getCustomerId() {
        return customerId;
    }

    // Computes the stock shown to the customer:
    // actual stock minus the quantity already in this customer's cart.
    public int getAvailableStock(FoodItem item) {
        int totalQuantity = 0;

        for (int i = 0; i < foodCart.size(); i++) {
            if (foodCart.get(i).getFoodId() == item.getFoodId()) {
                totalQuantity += foodQuantities.get(i);
            }
        }
        return item.getStock() - totalQuantity;
    }

    // STEP 1: Show the food menu, grouped by category.
    public void displayFoodMenu(ArrayList<FoodItem> foodItems) {

        // foodNumber is for display purpose.
        // To make it easy for customer to choose a dish.
        int foodNumber = 1;
        System.out.println("========================================");
        System.out.println("       ===== FOOD MENU =====");
        System.out.println("========================================");
        System.out.println();
        System.out.println("       ----- MAIN DISH -----");

        // Using enhanced for loop
        // Displays main dishes and its information
        for (FoodItem item : foodItems) {

            if (item.getCategory().equalsIgnoreCase("Main Dish")) {
                System.out.println(foodNumber + ". " + item.getFoodName() + " - PHP" + item.getPrice() + " - Stock: "
                        + getAvailableStock(item));
                foodNumber++;
            }
        }

        System.out.println("\n        ----- DRINKS -----");

        // Using enhanced for loop
        // Displays drinks and its information
        for (FoodItem item : foodItems) {

            if (item.getCategory().equalsIgnoreCase("Drinks")) {
                System.out.println(foodNumber + ". " + item.getFoodName() + " - PHP" + item.getPrice() + " - Stock: "
                        + getAvailableStock(item));
                foodNumber++;
            }
        }

        System.out.println("\n         ----- SOUP -----");

        // Using enhanced for loop
        // Displays soups and its information
        for (FoodItem item : foodItems) {

            if (item.getCategory().equalsIgnoreCase("Soup")) {
                System.out.println(foodNumber + ". " + item.getFoodName() + " - PHP" + item.getPrice() + " - Stock: "
                        + getAvailableStock(item));
                foodNumber++;
            }
        }

    }

    // STEP 2: Find the food that matches the number the customer chose.
    // It counts in the same order as displayFoodMenu().
    public FoodItem getFoodByNumber(ArrayList<FoodItem> foodItems, int numberSelected) {

        int foodNumber = 1;

        // The enhanced for loop block is used to check every food in the list.
        for (FoodItem item : foodItems) {

            // The if block is used to check if the current food item belongs to the Main
            // Dish.
            if (item.getCategory().equalsIgnoreCase("Main Dish")) {
                // Checks if the food/menu number matches the customer's selected number.
                if (foodNumber == numberSelected) {
                    // If it matches, returns the selected food item.
                    return item;
                }

                // Increases the menu number by 1
                foodNumber++;
            }
        }
        // The enhanced for loop block is used to check every food in the list.
        for (FoodItem item : foodItems) {
            // The if block is used to check if the current food item belongs to the Drinks.
            if (item.getCategory().equalsIgnoreCase("Drinks")) {
                // Checks if the food/menu number matches the customer's selected number.
                if (foodNumber == numberSelected) {
                    // If it matches, returns the selected food item.
                    return item;
                }
                // Increases the menu number by 1
                foodNumber++;
            }
        }
        // The enhanced for loop block is used to check every food in the list.
        for (FoodItem item : foodItems) {
            // The if block is used to check if the current food item belongs to the Soup.
            if (item.getCategory().equalsIgnoreCase("Soup")) {
                // Checks if the food/menu number matches the customer's selected number.
                if (foodNumber == numberSelected) {
                    // If it matches, returns the selected food item.
                    return item;
                }
                // Increases the menu number by 1
                foodNumber++;
            }
        }

        // It returns null if the number entered do not match with food items.
        // For example, if the customer enters 10, but the menu has only 9 item, the
        // method will return null.
        return null;

    }

    // STEP 3: Check that the cart quantity plus the new quantity
    // does not exceed the available stock.
    public boolean checkFoodStock(FoodItem item, int quantity) {
        int totalQuantity = 0;

        for (int i = 0; i < foodCart.size(); i++) {
            if (foodCart.get(i).getFoodId() == item.getFoodId()) {
                totalQuantity += foodQuantities.get(i);
            }
        }

        if (item.hasEnoughStock(totalQuantity + quantity)) {

            // return true if the requested quantity is available.
            return true;
        }
        // return false if the requested quantity is not available.
        return false;
    }

    // Checks if the entered quantity is valid.
    public boolean isValidQuantity(int quantity) {
        // Checks if the entered quantity is greater than zero.
        // This method is used to avoid customers zero or negative numbers.
        if (quantity > 0) {
            return true;
        }

        return false;
    }

    // STEP 4: Add the food and its quantity to the cart.
    public void addToCart(FoodItem item, int quantity) {
        foodCart.add(item);
        foodQuantities.add(quantity);
    }

    // STEP 5: Compute the total amount of the cart.
    public double calculateTotal() {

        // Starts at 0 because the cart has no food item to calculate.
        double total = 0;

        // The for loop is used to check every food inside the cart.
        for (int i = 0; i < foodCart.size(); i++) {

            // Gets the food item inside the cart then stores it on variable named 'item'.
            // It also gets its matching quantity.
            FoodItem item = foodCart.get(i);
            int quantity = foodQuantities.get(i);

            // Multiplies the food price by its quantities.
            total += item.getPrice() * quantity;
        }

        // Returns the calculated total.
        return total;
    }

    // STEP 6: Show the order summary before the customer confirms.
    public void displayCartSummary() {
        System.out.println("========================================");
        System.out.println("   ===== CUSTOMER ORDER SUMMARY =====");

        // The for loop is used to check every food inside the cart.
        for (int i = 0; i < foodCart.size(); i++) {
            // Gets the item and its quantity inside the cart then stores it on variable
            // named 'item' and 'quantity'.
            FoodItem item = foodCart.get(i);
            int quantity = foodQuantities.get(i);

            // Calculates the total of the current food item.
            double total = item.getPrice() * quantity;

            // Displays the food item information.
            System.out.println(item.getFoodName() + " - PHP" + item.getPrice() + " x " + quantity + " = PHP" + total);

        }

        System.out.println("========================================");
        System.out.println("Total Amount: PHP" + calculateTotal());
    }

    // Shows the cart with item numbers so the customer can choose what to remove.
    public void displayCartForRemoval() {
        System.out.println("          ===== YOUR CART =====");

        for (int i = 0; i < foodCart.size(); i++) {
            FoodItem item = foodCart.get(i);
            int quantity = foodQuantities.get(i);

            System.out.println((i + 1) + ". "
                    + item.getFoodName() + " - PHP"
                    + item.getPrice() + " x " + quantity);
        }
    }

    // Return copies of the lists, so other classes cannot change the real cart.
    // Main uses them to create the Order.
    public ArrayList<FoodItem> getFoodCart() {
        return new ArrayList<>(foodCart);
    }

    public ArrayList<Integer> getFoodQuantities() {
        return new ArrayList<>(foodQuantities);
    }

    // Empties the cart after an order is confirmed,
    // or when the customer chooses Clear Cart.
    public void clearFoodCart() {
        foodCart.clear();
        foodQuantities.clear();
    }

    // Removes one item and its quantity using the number shown on screen.
    public boolean removeFromCart(int cartNumber) {
        if (cartNumber < 1 || cartNumber > foodCart.size()) {
            return false;
        }

        int index = cartNumber - 1;

        foodCart.remove(index);
        foodQuantities.remove(index);

        return true;
    }

}