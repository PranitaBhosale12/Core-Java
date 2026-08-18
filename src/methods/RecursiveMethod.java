package methods;

public class RecursiveMethod {

    public static int factorial(int number) {

        if (number == 1) {
            return 1;
        }

        return number * factorial(number - 1);
    }

    public static void main(String[] args) {

        int result = factorial(5);

        System.out.println("Factorial = " + result);
    }
}
