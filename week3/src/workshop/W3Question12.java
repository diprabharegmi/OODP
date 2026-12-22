
package workshop;

import java.util.ArrayList;

public class W3Question12 {

    public static void main(String[] args) {

        ArrayList<Competitor> competitors =
            new ArrayList<>();

        competitors.add(
            new ArcheryCompetitor(101, "Ram")
        );

        competitors.add(
            new EsportsCompetitor(102, "Shyam")
        );

        competitors.add(
            new ShootingCompetitor(103, "Hari")
        );

        for (Competitor c : competitors) {

            if (c instanceof ArcheryCompetitor) {

                ArcheryCompetitor a =
                    (ArcheryCompetitor) c;

                a.practiceArchery();

            } else if (c instanceof EsportsCompetitor) {

                EsportsCompetitor e =
                    (EsportsCompetitor) c;

                e.getGamePlayed();

            } else if (c instanceof ShootingCompetitor) {

                ShootingCompetitor s =
                    (ShootingCompetitor) c;

                s.practiceShooting();
            }
        }
    }
}
