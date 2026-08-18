package methods;

public class InstanceMethod {

    void display() {

        System.out.println("This is an Instance Method.");
    }

    public static void main(String[] args) {

        InstanceMethod obj = new InstanceMethod();

        obj.display();
    }
}
