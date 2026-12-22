
package workshop;

public class W3Question13 {

    public static void main(String[] args) {

        // Creating EsportsCompetitor
        EsportsCompetitor esports =
            new EsportsCompetitor(102, "Shyam");

        // Upcasting
        Competitor c = esports;

        System.out.println("Overall Score: " +
                           c.getOverallScore());

        // Safe downcasting using instanceof
        if (c instanceof EsportsCompetitor) {

            EsportsCompetitor e =
                (EsportsCompetitor) c;

            e.getGamePlayed();
        }
    }
}
