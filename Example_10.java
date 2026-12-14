package week_2;

interface Swimable {
    void swim();
}

interface Flyables {
    void fly();
}

class Duck implements Swimable, Flyables {

    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class Example_10 {

    public static void main(String[] args) {

        Duck duck = new Duck();

        duck.swim();
        duck.fly();
    }
}