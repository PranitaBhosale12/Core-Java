package Operators;

public class LogicalOperators {

    public static void main(String[] args) {

        int age = 21;
        boolean isPlaced = true;

        System.out.println("AND Operator : " + (age >= 18 && isPlaced));
        System.out.println("OR Operator  : " + (age < 18 || isPlaced));
        System.out.println("NOT Operator : " + (!isPlaced));
    }
}
