
package workshop;

public class ArcheryCompetitor extends Competitor {

    public ArcheryCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }

    @Override
    public double getOverallScore() {
        return 85.0;
    }

    public void practiceArchery() {
        System.out.println(name + " is practising archery.");
    }
}
