
package workshop;

public class W3Question11 {

    public static void main(String[] args) {

        // Child object stored in parent reference
        W3Competitor c = new AdvancedCompetitor(
            104,
            new W3Name("Sita", "Sharma"),
            "Nepal"
        );

        // Downcasting
        AdvancedCompetitor advanced =
            (AdvancedCompetitor) c;

        // Calling child-specific method
        advanced.extraTraining();
    }
}
