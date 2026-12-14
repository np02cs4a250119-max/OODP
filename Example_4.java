package week_2;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Animals {
    public void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends Animals implements Flyable {
    @Override
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class Example_4 {
    public static void main(String[] args) {

        Eagle e1 = new Eagle();

        e1.eat();
        e1.fly();
    }
}