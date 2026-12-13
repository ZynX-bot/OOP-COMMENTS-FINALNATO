import java.util.ArrayList;

// CLASS: Order
// SYSTEM ROLE: The record of one confirmed order. It connects the customer side
// and the staff side: the customer creates it and the staff updates its status.
// STATUS FLOW: Pending -> Preparing -> Ready -> Completed
public class Order {

    // Instance fields used to store the information of each order.
    private int orderId; // Unique number assigned for each order
    private Customer customer; // Customer who placed the order.
    private ArrayList<FoodItem> orderedItems; // List of food items included in the order.
    private ArrayList<Integer> orderedQuantities; // Quantity of each food item (NOTE: Must be same index as
    // orderedItems).
    private double totalAmount; // Total price of the order.
    private String orderStatus; // Current status of the order. Ex. values: "Pending", "Preparing", "Ready", and
    // "Completed".

    // Constructor: called by Main when the customer answers Yes to buy the cart.
    public Order(int orderId, Customer customer, ArrayList<FoodItem> items,
                 ArrayList<Integer> quantities, double totalAmount) {
        this.orderId = orderId;
        this.customer = customer;

        // Make COPIES of the lists.
        // If the customer's cart is cleared later, the order keeps its items.
        orderedItems = new ArrayList<>(items);
        orderedQuantities = new ArrayList<>(quantities);

        this.totalAmount = totalAmount;

        // Sets the starting status of every new order.
        orderStatus = "Pending";
    }

    // Getter methods (used by Main and Staff to read the order safely).

    // Returns the order ID.
    public int getOrderId() {
        return orderId;
    }

    // Returns the customer object who placed the order.
    public Customer getCustomer() {
        return customer;
    }

    // Returns the Customer ID of the customer who placed the order.
    public int getCustomerId() {
        return customer.getCustomerId();
    }

    // Returns a copy of the list of ordered food items.
    public ArrayList<FoodItem> getOrderedItems() {
        return new ArrayList<>(orderedItems);
    }

    // Returns a copy of the quantities of each ordered food items.
    public ArrayList<Integer> getOrderedQuantities() {
        return new ArrayList<>(orderedQuantities);
    }

    // Returns the total amount of the order.
    public double getTotalAmount() {
        return totalAmount;
    }

    // Returns the current status of the order.
    public String getOrderStatus() {
        return orderStatus;
    }

    // Shows the order receipt: customer, items, quantities, subtotals and total.
    public void displayOrderDetails() {
        System.out.println("       ===== ORDER DETAILS ====="); // Kiwi
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customer.getUserName());
        System.out.println("-------------------------");

        // The same index i is used for both lists
        // For loop that goes through the ordered items and gets their matching
        // quantities.
        for (int i = 0; i < orderedItems.size(); i++) {
            FoodItem item = orderedItems.get(i);
            int quantity = orderedQuantities.get(i);
            double subtotal = item.getPrice() * quantity;

            System.out.println(item.getFoodName() + " - PHP" + item.getPrice()
                    + " x " + quantity + " = PHP" + subtotal);
        }

        System.out.println("-------------------------");
        System.out.println("Total Amount: PHP" + totalAmount);
    }

    // STAFF FLOW: Update Order Status.
    // Only the next status in the sequence is allowed. It returns false if the
    // request skips a step, goes back, or uses an unknown word.
    public boolean setOrderStatus(String newStatus) {
        if (orderStatus.equals("Pending") && "Preparing".equalsIgnoreCase(newStatus)) {
            orderStatus = "Preparing";
            return true;
        }

        if (orderStatus.equals("Preparing") && "Ready".equalsIgnoreCase(newStatus)) {
            orderStatus = "Ready";
            return true;
        }

        if (orderStatus.equals("Ready") && "Completed".equalsIgnoreCase(newStatus)) {
            orderStatus = "Completed";
            return true;
        }

        // Any other change is rejected.
        return false;
    }

    // Shows the current status, with a message when it is Ready or Completed.
    public void displayOrderStatus() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Status: " + orderStatus);

        if (orderStatus.equals("Ready")) {
            System.out.println("Your order is ready for pickup!");
        } else if (orderStatus.equals("Completed")) {
            System.out.println("Your order has been picked up.");
        }

    }
}