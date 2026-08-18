package oops;

public class ClassAndObject {

    public static void main(String[] args) {

        Student student = new Student();

        student.id = 101;
        student.name = "Pranita";
        student.percentage = 80.5;

        student.displayDetails();
    }
}
