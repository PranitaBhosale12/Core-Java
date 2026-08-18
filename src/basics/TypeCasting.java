package basics;

public class TypeCasting {

    public static void main(String[] args) {

        // Implicit Type Casting (Widening)
        int number = 100;
        double value = number;

        System.out.println("Implicit Type Casting");
        System.out.println("Integer Value : " + number);
        System.out.println("Double Value  : " + value);

        // Explicit Type Casting (Narrowing)
        double salary = 60000.75;
        int newSalary = (int) salary;

        System.out.println("\nExplicit Type Casting");
        System.out.println("Double Salary : " + salary);
        System.out.println("Integer Salary: " + newSalary);
    }
}
