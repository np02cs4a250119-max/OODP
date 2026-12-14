package week_2;

class Vehicle {
    public void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {

    @Override
    public void start() {

        super.start();

        System.out.println("Car started.");
    }
}

// Main class
public class Example_6 {
    public static void main(String[] args) {

        Car car = new Car();
        car.start();
    }
}