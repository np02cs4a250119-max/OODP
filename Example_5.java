package week_2;

class Animal1 {

    Animal1() {
        System.out.println("Animal created");
    }
}

class Dogs extends Animal1 {

    Dogs() {
        super(); 
        System.out.println("Dog created");
    }
}

// Main class
public class Example_5 {
    public static void main(String[] args) {

        Dogs d = new Dogs();

    }
}