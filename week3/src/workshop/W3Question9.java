
package workshop;

public class W3Question9 {

    public static void main(String[] args) {

        // Creating a child-class object
        ArcheryCompetitor archery =
            new ArcheryCompetitor(101, "Ram");

        // Upcasting to parent class
        Competitor c = archery;

        // Calling the overridden method
        System.out.println("Overall Score: " +
                           c.getOverallScore());

        // Trying to access child-specific method
        // c.practiceArchery();
    }
}
