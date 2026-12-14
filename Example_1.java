package week_2;

class vehicle1 {

    void start() {
        System.out.println("Vehicle started.");
    }
}

class car extends vehicle1 {
    void start() {
        System.out.println("Car started.");
    }
}

public class Example_1 {
	
	public static void main(String [] args) {
		car c = new car();
		c.start();
	}

}
