
package workshop;

import java.util.ArrayList;

public class W3Question10 {

    public static void main(String[] args) {

        // Creating different competitors
        ArcheryCompetitor a =
            new ArcheryCompetitor(101, "Ram");

        EsportsCompetitor e =
            new EsportsCompetitor(102, "Shyam");

        ShootingCompetitor s =
            new ShootingCompetitor(103, "Hari");

        // Upcasting and storing in ArrayList
        ArrayList<Competitor> competitors =
            new ArrayList<>();

        competitors.add(a);
        competitors.add(e);
        competitors.add(s);

        // Displaying full details
        for (Competitor c : competitors) {
            System.out.println(c.getFullDetails());
        }
    }
}
