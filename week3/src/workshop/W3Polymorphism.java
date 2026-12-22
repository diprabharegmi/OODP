
package workshop;

public class W3Polymorphism {

    public static void main(String[] args) {

        W3Name name = new W3Name("Alex", "Smith");

        // Runtime polymorphism
        W3Competitor c = new AdvancedCompetitor(
            101, name, "Nepal"
        );

        System.out.println("Overall Score: " + c.getOverallScore());

        // Normal average
        double[] scores = {80, 90, 70, 85};

        System.out.println("Average Score: "
            + c.getOverallScore(scores));

        // Weighted average
        double[] weights = {0.2, 0.3, 0.3, 0.2};

        System.out.println("Weighted Average: "
            + c.getOverallScore(scores, weights));
        
        
        System.out.println("Competitor ID: " + c.getCompetitorID());

        // Try changing the ID
        // c.competitorID = 200;
    }
}
