// Abstract base class representing a general user in the ordering system.
// Cannot be instantiated directly; meant to be extended by concrete roles like Customer and Staff.
public abstract class User {

    // Encapsulated field storing the user's display name.
    private String userName;

    // Constructor initializes common state shared by all subclasses.
    public User(String userName) {
        this.userName = userName;
    }

    // Setter methods.

    // Updates the user's name.
    public void setUserName(String userName) {
        this.userName = userName;
    }

    // Retrieves the user's name.
    public String getUserName() {
        return userName;
    }

    // Requires both Customer and Staff provide their own implementations.
    // Additionally, abstract method is used to make sure that the concrete class
    // implements it. For example, the Customer and Employee has different version
    // of the method.
    // Demonstrates runtime polymorphism when called through a User/Customer/Staff reference.
    public abstract void displayMenu();

}