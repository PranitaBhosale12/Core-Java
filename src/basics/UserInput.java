package basics;
import java.util.Scanner;

public class UserInput {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Taking String input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Taking int input
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Taking float input
        System.out.print("Enter your percentage: ");
        float percentage = scanner.nextFloat();

        // Taking char input
        System.out.print("Enter your grade: ");
        char grade = scanner.next().charAt(0);

        // Taking boolean input
        System.out.print("Are you placed (true/false): ");
        boolean isPlaced = scanner.nextBoolean();

        // Displaying the input
        System.out.println("\n----- Student Details -----");
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Percentage : " + percentage);
        System.out.println("Grade      : " + grade);
        System.out.println("Placed     : " + isPlaced);

        scanner.close();
    }
}
