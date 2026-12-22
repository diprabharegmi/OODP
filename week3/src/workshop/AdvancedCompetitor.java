
package workshop;

public class AdvancedCompetitor extends W3Competitor {

    public AdvancedCompetitor(int id, W3Name name, String country) {
        super(id, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return 95;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is attending extra training.");
    }
}
