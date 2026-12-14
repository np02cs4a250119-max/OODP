package week_2;

class Person {
    public void displayInfo() {
        System.out.println("This is a person.");
    }
}

class Employee extends Person {
    public void displayRole() {
        System.out.println("Role: Employee");
    }
}

class Manager extends Employee {
    public void displayDepartment() {
        System.out.println("Department: Management");
    }
}

public class Example_2 {
    public static void main(String[] args) {

        Manager m = new Manager();

        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}