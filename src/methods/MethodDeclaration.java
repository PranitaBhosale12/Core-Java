package methods;

public class MethodDeclaration {

    // Method Declaration
    public static void displayMessage() {
        System.out.println("Welcome to Java Methods!");
    }

    public static void main(String[] args) {

        // Method Calling without object
        displayMessage();

        // Method Calling with Object
        MethodDeclaration m = new MethodDeclaration();
        m.displayMessage();

    }
}
