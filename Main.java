
package week_3;

public class Main {

    public static void main(String[] args) {

        // Creating Name objects
        Name n1 = new Name("Ram", "Sharma");
        Name n2 = new Name("Hari", "Thapa");
        Name n3 = new Name("Sita", "Rai");


        // Creating competitor objects
        BeginnerCompetitor b = new BeginnerCompetitor(101, n1, "Nepal");

        IntermediateCompetitor i = new IntermediateCompetitor(102, n2, "India");

        AdvancedCompetitor a = new AdvancedCompetitor(103, n3, "Japan");


        // Display competitor details
        System.out.println("----- COMPETITOR DETAILS -----");

        b.getFullDetails();
        System.out.println();

        i.getFullDetails();
        System.out.println();

        a.getFullDetails();


        // Testing method overriding
        System.out.println("\n----- METHOD OVERRIDING -----");

        System.out.println("Beginner Score: " + b.getOverallScore());

        System.out.println("Intermediate Score: " + i.getOverallScore());

        System.out.println("Advanced Score: " + a.getOverallScore());


        // Testing method overloading
        System.out.println("\n----- METHOD OVERLOADING -----");

        System.out.println("Average Score: " + b.getOverallScore());

        System.out.println("Weighted Average: " + b.getOverallScore("Advanced"));


        // Testing runtime polymorphism
        System.out.println("\n----- RUNTIME POLYMORPHISM -----");

        XXXCompetitor c = new AdvancedCompetitor(104, new Name("John", "Smith"), "USA");

        System.out.println("Overall Score: " + c.getOverallScore());


        System.out.println("\n----- UPCASTING -----");

        XXXCompetitor upcast = new AdvancedCompetitor(105,new Name("Alex", "Brown"), "UK");

        System.out.println("Score: " + upcast.getOverallScore());


        // Testing downcasting
        System.out.println("\n----- DOWNCASTING -----");

        AdvancedCompetitor downcast = (AdvancedCompetitor) upcast;

        downcast.extraTraining();

    }
}
