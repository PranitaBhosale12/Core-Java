package constructor;

public class CopyConstructor {

    int id;
    String name;

    CopyConstructor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Copy Constructor
    CopyConstructor(CopyConstructor student) {
        this.id = student.id;
        this.name = student.name;
    }

    void display() {
        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);
    }

    public static void main(String[] args) {

        CopyConstructor student1 = new CopyConstructor(101, "Pranita");

        CopyConstructor student2 = new CopyConstructor(student1);

        student1.display();

        System.out.println();

        student2.display();
    }
}
