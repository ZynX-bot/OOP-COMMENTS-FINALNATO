// Food Ordering System
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// CLASS: Main (starting point of the system)
// SYSTEM ROLE: Creates the data, shows the menus and connects all classes.
//
// OVERALL FLOW:
// 1. Load the default food items.
// 2. Show the Main Menu: Customer, Staff, Check Order Status, or Exit.
// 3. Customer: enter name -> choose food -> cart -> confirm order.
// 4. Staff: log in -> view orders, manage stock, update status.
// 5. The customer checks the order status using the Customer ID.
// Data is kept in memory only, so it is cleared when the program closes.
public class Main {
    public static void main(String[] args) {

        // Shared data used by the whole system.
        ArrayList<FoodItem> foodItems = new ArrayList<>();
        ArrayList<Order> orders = new ArrayList<>();
        HashMap<Integer, Customer> customers = new HashMap<>();

        // Counters that give each order and customer a unique ID.
        int nextOrderId = 1;
        int nextCustomerId = 1;

        Scanner sc = new Scanner(System.in);

        // Fixed staff login account.
        String staffUserName = "admin";
        String staffPassword = "admin123";

        // Default Food items
        // 1st argument = FoodId, 2nd = Food Name, 3rd = Price, Fourth = Stock, Last =
        // Category
        foodItems.add(new FoodItem(1, "Diwata Chicken", 120, 15, "Main Dish"));
        foodItems.add(new FoodItem(2, "Crispy Pork Sisig", 99, 10, "Main Dish"));
        foodItems.add(new FoodItem(3, "Sizzling Liempo", 105, 5, "Main Dish"));

        foodItems.add(new FoodItem(4, "Iced Tea", 20, 15, "Drinks"));
        foodItems.add(new FoodItem(5, "Coke", 20, 15, "Drinks"));
        foodItems.add(new FoodItem(6, "Gulaman", 20, 15, "Drinks"));

        foodItems.add(new FoodItem(7, "Sinigang", 130, 3, "Soup"));
        foodItems.add(new FoodItem(8, "Bulalo", 150, 3, "Soup"));
        foodItems.add(new FoodItem(9, "Nilaga", 160, 3, "Soup"));

        // MAIN LOOP: Keeps showing the Main Menu until the user chooses Exit.
        boolean isRunning = true;
        System.out.println();
        System.out.println("===== WELCOME TO CONCHING'S ORDERING SYSTEM =====");
        System.out.println();

        while (isRunning) {
            System.out.println("========================================");
            System.out.println("          ===== MAIN MENU =====");
            System.out.println("========================================");
            System.out.println("[1] Customer");
            System.out.println("[2] Staff");
            System.out.println("[3] Check Existing Order Status");
            System.out.println("[4] Exit");
            System.out.println("========================================");

            System.out.print("Enter your choice (1-4): ");
            String input = sc.nextLine();

            // Using regular expression (REGEX) to make sure the user selects a valid option
            // from the main menu.
            if (!input.matches("[1-4]")) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                continue;
            }

            // Converts from string to int and stores it in 'choice' variable.
            int choice = Integer.parseInt(input);

            switch (choice) {
                // [1] CUSTOMER: Register the name, then open the customer menu.
                case 1 -> {

                    String customerName;
                    while (true) {
                        System.out.print("\nEnter your name: ");
                        customerName = sc.nextLine().trim();

                        // Checks the customer's name before creating a customer account.
                        // Allows lowercase and uppercase letters. It also allows space, apostrophe, or
                        // hyphen.
                        if (!customerName.matches("[a-zA-Z]+([ '-][a-zA-Z]+)*")) {
                            System.out.println("Invalid name. Please use letters only.");
                            continue;
                        }

                        break;

                    }

                    // Create the customer and save it using the Customer ID as the key.
                    Customer customer = new Customer(nextCustomerId, customerName);
                    customers.put(nextCustomerId, customer);
                    nextCustomerId++;

                    System.out.println("Your Customer ID is: " + customer.getCustomerId());
                    boolean isCustomerMenuRunning = true;

                    // CUSTOMER MENU LOOP: Repeats until the customer returns to the Main Menu.
                    while (isCustomerMenuRunning) {

                        // Displays the available customer menu
                        customer.displayMenu();

                        System.out.print("\nEnter your choice (1-6): ");
                        String customerInput = sc.nextLine();

                        // Checks if the customer enters a number from 1 to 6.
                        if (!customerInput.matches("[1-6]")) {
                            System.out.println("Invalid input. Please enter a number from 1 to 6.");
                            continue;
                        }

                        int customerChoice = Integer.parseInt(customerInput);

                        // Checks which customer menu is selected.
                        switch (customerChoice) {
                            // [1] View Food Menu: choose food, enter quantity, add to cart.
                            case 1 -> {
                                // Controls the food selection process.
                                // Loops until the customer chooses to return to the customer menu.
                                boolean isSelectingFood = true;
                                boolean isReturningToCustomerMenu = false;
                                while (isSelectingFood) {
                                    // Displays all available food items.
                                    customer.displayFoodMenu(foodItems);

                                    System.out.print("\nEnter food number (0 to return to customer menu): ");
                                    String foodInput = sc.nextLine();
                                    int foodNumberChoice;

                                    // Checks if the input is zero or a positive whole number.
                                    if (!foodInput.matches("0|[1-9][0-9]*")) {
                                        System.out.println("Invalid input. Please enter a valid food number.");
                                        continue;
                                    }

                                    // Converts the food number from string to integer.
                                    // Prevents error when entering large numbers.
                                    try {
                                        foodNumberChoice = Integer.parseInt(foodInput);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Invalid input. Number is too large.");
                                        continue;
                                    }

                                    // Returns to the customer menu when the customer enters 0.
                                    if (foodNumberChoice == 0) {
                                        System.out.println("Returning to customer menu...");
                                        isSelectingFood = false;
                                        isReturningToCustomerMenu = true;
                                        continue;
                                    }

                                    // Checks if the selected food is existing in the menu.
                                    if (foodNumberChoice < 1 || foodNumberChoice > foodItems.size()) {
                                        System.out.println(
                                                "Invalid food number. Please select a valid food number from the menu.");
                                        continue;
                                    }

                                    // Gets the selected food item from the food menu.
                                    FoodItem selectedFood = customer.getFoodByNumber(foodItems, foodNumberChoice);
                                    // Provides details of selected food.

                                    System.out.println("========================================");
                                    System.out.println("Selected Food: " + selectedFood.getFoodName());
                                    System.out.println("Price: PHP" + selectedFood.getPrice());
                                    System.out.println("Available Stock: " + customer.getAvailableStock(selectedFood));
                                    System.out.println("========================================");

                                    // Checks if selected food has enough stock.
                                    if (!customer.checkFoodStock(selectedFood, 1)) {
                                        System.out.println("Sorry, this food is currently out of stock.");
                                        continue;
                                    }

                                    int quantityChoice = 0;
                                    // Controls the input quantity until a valid input quantity is entered.
                                    boolean isValidQuantity = false;

                                    while (!isValidQuantity) {
                                        System.out.print("Enter quantity: ");
                                        String quantityInput = sc.nextLine();
                                        // Accepts positive whole numbers only.
                                        if (!quantityInput.matches("[1-9][0-9]*")) {
                                            System.out.println("Invalid input. Please enter a valid quantity.");
                                            continue;
                                        }
                                        // Converts the quantity input from string to integer.
                                        // Prevents errors if the entered number is too large.
                                        try {
                                            quantityChoice = Integer.parseInt(quantityInput);
                                        } catch (NumberFormatException e) {
                                            System.out.println("Invalid input. Number is too large.");
                                            continue;
                                        }
                                        // Checks if the entered quantity is valid.
                                        if (!customer.isValidQuantity(quantityChoice)) {
                                            System.out.println("Quantity must be greater than 0.");
                                            continue;
                                        }
                                        // Checks if there is enough stock for the requested quantity.
                                        if (!customer.checkFoodStock(selectedFood, quantityChoice)) {
                                            System.out.println(
                                                    "Insufficient stock. Available stock: "
                                                            + customer.getAvailableStock(selectedFood));
                                            continue;
                                        }
                                        // Ends the while loop when all validations are satisfied.
                                        isValidQuantity = true;

                                    }

                                    // Adds the selected food and quantity to food cart.
                                    customer.addToCart(selectedFood, quantityChoice);
                                    System.out.println("Food added to cart successfully!");
                                    System.out.print("Would you like to order another food? (Yes/No): ");
                                    // Checks if the customer enters Yes or No.
                                    boolean isValidChoice = false;
                                    while (!isValidChoice) {
                                        String anotherFoodChoice = sc.nextLine();
                                        // Stops the customer from selecting another food when customer enters No.
                                        if (anotherFoodChoice.equalsIgnoreCase("No")) {
                                            isSelectingFood = false;
                                            isValidChoice = true;

                                            System.out.println("\nYou have finished selecting your food.");
                                            System.out.println(
                                                    "You can view your selected items in the View Cart option.");
                                            System.out.println("Returning to Customer Menu...");

                                            // Allows the customer to select another food item.
                                        } else if (anotherFoodChoice.equalsIgnoreCase("Yes")) {
                                            isValidChoice = true;
                                            System.out.println("Select another food item.");
                                            // Repeats the propmt until the customer enters a valid answer.
                                        } else {
                                            System.out.println("Invalid input. Please enter Yes or No.");
                                            System.out.print("Would you like to order another food? (Yes/No): ");

                                        }
                                    }

                                }
                                // Returns to the customer menu without showing the food cart confirmation.
                                if (isReturningToCustomerMenu) {
                                    continue;
                                }

                            }
                            // [2] View Cart: review the items, then confirm or keep the cart.
                            case 2 -> {
                                System.out.println("========================================");
                                System.out.println("        ===== VIEW CART =====");
                                System.out.println("========================================");

                                // Checks if the cart is empty before displaying its contents.
                                if (customer.getFoodCart().isEmpty()) {
                                    System.out.println("Your cart is empty.");
                                } else {
                                    customer.displayCartSummary();

                                    String purchaseChoice = "";
                                    boolean isValidPurchaseChoice = false;

                                    while (!isValidPurchaseChoice) {
                                        System.out.print("\nDo you want to buy these items? (Yes/No): ");
                                        purchaseChoice = sc.nextLine();

                                        if (purchaseChoice.equalsIgnoreCase("Yes")
                                                || purchaseChoice.equalsIgnoreCase("No")) {
                                            isValidPurchaseChoice = true;
                                        } else {
                                            System.out.println("Invalid input. Please enter Yes or No.");
                                        }
                                    }

                                    if (purchaseChoice.equalsIgnoreCase("Yes")) {

                                        // CONFIRM ORDER: create the Order (status "Pending"), save it,
                                        // deduct the stock, clear the cart and print the receipt.
                                        double totalAmount = customer.calculateTotal();

                                        Order newOrder = new Order(
                                                nextOrderId,
                                                customer,
                                                customer.getFoodCart(),
                                                customer.getFoodQuantities(),
                                                totalAmount);

                                        orders.add(newOrder);

                                        for (int i = 0; i < newOrder.getOrderedItems().size(); i++) {
                                            FoodItem item = newOrder.getOrderedItems().get(i);
                                            int quantity = newOrder.getOrderedQuantities().get(i);

                                            item.reduceStock(quantity);
                                        }

                                        nextOrderId++;
                                        customer.clearFoodCart();
                                        System.out.println("========================================");
                                        System.out.println("        ===== ORDER RECEIPT =====");
                                        System.out.println("========================================");

                                        newOrder.displayOrderDetails();
                                        newOrder.displayOrderStatus();

                                        System.out.println("Order confirmed!");

                                    }

                                    else if (purchaseChoice.equalsIgnoreCase("No")) {
                                        System.out.println("Your cart is saved.");
                                    }

                                }
                            }
                            // [3] Remove one item from the cart.
                            case 3 -> {
                                System.out.println("========================================");
                                System.out.println("    ===== REMOVE ITEM FROM CART =====");
                                System.out.println("========================================");
                                // Prevents removal of items if there is no items in the food cart.
                                if (customer.getFoodCart().isEmpty()) {
                                    System.out.println("Your cart is empty.");
                                    continue;
                                }

                                // Displays the cart items with their item number.
                                customer.displayCartForRemoval();
                                // Repeats the prompt until an item is removed or the action is cancelled.
                                while (true) {
                                    System.out.print("Enter cart item number to remove (0 to cancel): ");

                                    String removeInput = sc.nextLine();
                                    // Checks if the input is zero or a positive whole number.
                                    if (!removeInput.matches("0|[1-9][0-9]*")) {
                                        System.out.println("Invalid input. Please enter a valid cart number.");
                                        continue;
                                    }

                                    int cartNumber;
                                    // Converts the cart number from string to integer.
                                    // Prevents errors if the entered number is too large.
                                    try {
                                        cartNumber = Integer.parseInt(removeInput);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Invalid input. Number is too large.");
                                        continue;
                                    }
                                    // Cancels the removal if the customer enters 0.
                                    if (cartNumber == 0) {
                                        System.out.println("Item removal cancelled.");
                                        break;
                                    }
                                    // Removes the selected item in the food cart if the number exists.
                                    if (customer.removeFromCart(cartNumber)) {
                                        System.out.println("Item removed from cart successfully!");
                                        break;
                                    } else {
                                        System.out.println("Invalid cart number. Please select an existing item.");
                                    }
                                }
                            }
                            // [4] Clear all items in the cart.
                            case 4 -> {
                                // Checks if the food cart is empty before displaying its contents.
                                if (customer.getFoodCart().isEmpty()) {
                                    System.out.println("Your cart is already empty.");
                                    continue;
                                }

                                // Asks for confirmation before clearing the cart.
                                System.out.print("Are you sure you want to clear your cart? (Yes/No): ");
                                String clearCartChoice = sc.nextLine();
                                // Clears the food cart when the customer enters Yes.
                                if (clearCartChoice.equalsIgnoreCase("Yes")) {
                                    customer.clearFoodCart();
                                    System.out.println("Cart cleared successfully!");

                                    // Keeps the items in the food cart.
                                } else if (clearCartChoice.equalsIgnoreCase("No")) {
                                    System.out.println("Clear cart cancelled.");
                                    // Displays an error when the customer enters an invalid answer.
                                } else {
                                    System.out.println("Invalid input. Cart was not cleared.");
                                }
                            }

                            // [5] Check the status of orders using a Customer ID.
                            case 5 -> {
                                // Displays the order status section.
                                System.out.println("========================================");
                                System.out.println("    ===== CHECK ORDER STATUS =====");
                                System.out.println("========================================");

                                int enteredCustomerId = 0;
                                boolean isCancelled = false;

                                while (true) {
                                    System.out.print("Enter your Customer ID (0 to cancel): ");
                                    String customerIdInput = sc.nextLine();

                                    System.out.println();

                                    // Cancels the checking of Order status if the entered value is 0.
                                    if (customerIdInput.equals("0")) {
                                        System.out.println("Order status checking cancelled.");
                                        isCancelled = true;
                                        break;
                                    }

                                    // Checks if the entered Customer ID is valid.
                                    if (!customerIdInput.matches("[1-9][0-9]*")) {
                                        System.out.println("Invalid Customer ID. Please enter a valid number.");
                                        continue;
                                    }

                                    try {
                                        // Converts the entered Customer ID from string into an integer.
                                        // Prevents errors if the customer enters invalid answer.
                                        enteredCustomerId = Integer.parseInt(customerIdInput);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Invalid Customer ID. Please enter a number.");
                                        continue;
                                    }

                                    Customer foundCustomer = customers.get(enteredCustomerId);

                                    // Displays when entered Customer ID is not existing.
                                    if (foundCustomer == null) {
                                        System.out.println("Customer ID not found. Please try again.");
                                        continue;
                                    }
                                    break;

                                }

                                if (!isCancelled) {
                                    boolean hasOrders = false;

                                    for (Order order : orders) {
                                        if (order.getCustomerId() == enteredCustomerId) {
                                            order.displayOrderStatus();
                                            hasOrders = true;
                                        }
                                    }

                                    if (!hasOrders) {
                                        System.out.println("You don't have any confirmed orders yet.");
                                    }

                                }

                            }

                            // [6] Return to the Main Menu.
                            case 6 -> {
                                isCustomerMenuRunning = false;
                            }
                            // Handles the invalid customer menu input.
                            default -> System.out.println("Invalid choice. Please enter a number from 1 to 6.");

                        }
                    }
                }
                // [2] STAFF: Log in, then open the staff menu.
                case 2 -> {

                    // Asks for staff credentials before displaying staff menu.
                    System.out.print("Enter username: ");
                    String enteredUserName = sc.nextLine();

                    System.out.print("Enter password: ");
                    String enteredPassword = sc.nextLine();

                    // A wrong username or password returns the user to the Main Menu.
                    if (!enteredUserName.equals(staffUserName)
                            || !enteredPassword.equals(staffPassword)) {
                        System.out.println("Invalid username or password.");
                        break;
                    }
                    // Displays a message when the login is successful.
                    System.out.println("Login successful!");

                    // Creates a staff account and displays staff menu.
                    Staff staff = new Staff("Admin");
                    boolean isStaffMenuRunning = true;

                    // STAFF MENU LOOP: Repeats until the staff logs out.
                    while (isStaffMenuRunning) {
                        staff.displayMenu();
                        System.out.println("========================================");
                        System.out.print("Enter your choice: ");
                        String staffInput = sc.nextLine();
                        // Accepts numbers from 1 to 5 only.
                        if (!staffInput.matches("[1-5]")) {
                            System.out.println("Invalid input. Please enter a number from 1 to 5.");
                            continue;
                        }
                        // Converts the staff's input from string to integer.
                        int staffChoice = Integer.parseInt(staffInput);

                        // Performs the action based on staff entered number.
                        switch (staffChoice) {
                            case 1 -> {
                                // Displays all pending orders.
                                staff.displayPendingOrders(orders);
                            }
                            case 2 -> {
                                // Displays all customer orders.
                                staff.displayAllOrders(orders);
                            }
                            case 3 -> {
                                // Allows the staff to manage food stock.
                                staff.manageFoodStock(foodItems, sc);
                            }

                            case 4 -> {
                                // Allows the staff to update the order status.
                                staff.updateOrderStatus(orders, sc);
                            }
                            case 5 -> {
                                // Stops the staff menu loop and returns to the main menu.
                                isStaffMenuRunning = false;
                                System.out.println("Staff logged out.");
                            }
                        }
                    }

                }

                // [3] CHECK EXISTING ORDER STATUS: an existing customer enters their ID
                // to see the order details and status, without registering again.
                case 3 -> {

                    System.out.println("========================================");
                    System.out.println(" ===== CHECK EXISTING ORDER STATUS =====");
                    System.out.println("========================================");

                    while (true) {
                        System.out.print("Enter your Customer ID (0 to return): ");
                        String customerIdInput = sc.nextLine();

                        if (customerIdInput.equals("0")) {
                            System.out.println("Returning to main menu...");
                            break;
                        }

                        if (!customerIdInput.matches("[1-9][0-9]*")) {
                            System.out.println("Invalid Customer ID.");
                            continue;
                        }

                        int enteredCustomerId;

                        try {
                            enteredCustomerId = Integer.parseInt(customerIdInput);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid Customer ID. Please enter a valid number.");
                            continue;
                        }

                        boolean hasOrders = false;

                        for (Order order : orders) {

                            if (order.getCustomerId() == enteredCustomerId) {
                                order.displayOrderDetails();
                                order.displayOrderStatus();
                                hasOrders = true;
                            }
                        }

                        if (!hasOrders) {
                            System.out.println("No orders found for this Customer ID.");
                            continue;
                        }

                        break;
                    }

                }

                // [4] EXIT: Ends the main loop and closes the program.
                case 4 -> {
                    // Displays an exit message when the user enters 4.
                    System.out.println("Thank you for using Conching's Ordering System! ");
                    isRunning = false;
                }

                default -> System.out.println("Invalid choice. Please enter a valid choice.");
            }
        }

    }
}