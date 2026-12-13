// CLASS: User (parent class of Customer and Staff)
// SYSTEM ROLE: Holds what every user has in common, which is the user name.
// It is abstract, so we cannot create a plain User object.
// OOP used: Abstraction and Inheritance.
public abstract class User {

    private String userName;

    // Called through super(userName) when a Customer or Staff object is created.
    public User(String userName) {
        this.userName = userName;
    }

    // Encapsulation: userName is private and is accessed only through these methods.

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    // Each child class must write its own menu (method overriding / polymorphism).
    // Customer shows the customer menu, and Staff shows the staff menu.
    public abstract void displayMenu();

}