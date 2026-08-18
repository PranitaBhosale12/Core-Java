package constructor;

public class ParameterizedConstructor {

    int id;
    String name;

    // Parameterized Constructor
    ParameterizedConstructor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);
    }

    public static void main(String[] args) {

        ParameterizedConstructor student =
                new ParameterizedConstructor(102, "Rahul");

        student.display();
    }
}
