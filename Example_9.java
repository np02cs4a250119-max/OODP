package week_2;

interface Runnable {
    void run();
}

class Car1 implements Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Example_9 {

    public static void main(String[] args) {

        Car1 car = new Car1();

        car.run();
    }
}