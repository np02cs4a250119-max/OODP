package week_2;

abstract class Appliance {

    public void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {

    @Override
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class Example_8 {

    public static void main(String[] args) {

        WashingMachine washingMachine = new WashingMachine();

        washingMachine.turnOn();
        washingMachine.operate();
    }
}