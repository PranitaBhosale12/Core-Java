package constructor;

public class ConstructorOverloading {

    int id;
    String name;

    ConstructorOverloading() {
        id = 100;
        name = "Default";
    }

    ConstructorOverloading(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);
    }

    public static void main(String[] args) {

        ConstructorOverloading student1 = new ConstructorOverloading();

        ConstructorOverloading student2 = new ConstructorOverloading(101, "Pranita");

        student1.display();

        System.out.println();

        student2.display();
    }
}
