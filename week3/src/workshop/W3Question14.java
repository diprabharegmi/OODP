
package workshop;

public class W3Question14 {

    public static void main(String[] args) {

        // Creating an ArcheryCompetitor
        ArcheryCompetitor archery =
            new ArcheryCompetitor(101, "Ram");

        // Upcasting
        Competitor c = archery;

        try {

            // Invalid downcasting
            EsportsCompetitor esports =
                (EsportsCompetitor) c;

            esports.getGamePlayed();

        } catch (ClassCastException ex) {

            System.out.println(
                "Invalid downcasting! " +
                "This is not an EsportsCompetitor."
            );
        }
    }
}
