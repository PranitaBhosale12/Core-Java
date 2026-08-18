package methods;

public class MethodWithParameters {

    public static void studentDetails(String name, int age) {

        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }

    public static void main(String[] args) {

        studentDetails("Pranita", 21);
    }
}
