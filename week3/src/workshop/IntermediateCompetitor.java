
package workshop;

public class IntermediateCompetitor extends W3Competitor {

    public IntermediateCompetitor(int id, W3Name name, String country) {
        super(id, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        return 75;
    }
}
