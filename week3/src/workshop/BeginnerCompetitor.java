
package workshop;

public class BeginnerCompetitor extends W3Competitor {

    public BeginnerCompetitor(int id, W3Name name, String country) {
        super(id, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return 50;
    }
}
