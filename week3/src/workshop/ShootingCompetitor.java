
package workshop;

public class ShootingCompetitor extends Competitor {

    public ShootingCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }

    @Override
    public double getOverallScore() {
        return 80.0;
    }

    public void practiceShooting() {
        System.out.println(name + " is practising shooting.");
    }
}
