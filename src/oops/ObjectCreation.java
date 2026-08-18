package oops;

public class ObjectCreation {

    public static void main(String[] args) {

        Car car1 = new Car();

        car1.brand = "BMW";
        car1.color = "Black";
        car1.price = 6500000;

        car1.displayCar();
    }
}
