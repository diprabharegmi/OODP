
package workshop;

public class W3Competitor {

    private final int competitorID;
    private W3Name name;
    private String level;
    private String country;

    // Constructor
    public W3Competitor(int competitorID, W3Name name,
                        String level, String country) {

        if (competitorID < 0) {
            throw new IllegalArgumentException(
                "Competitor ID cannot be negative."
            );
        }

        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    // Getters
    public int getCompetitorID() {
        return competitorID;
    }

    public W3Name getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    // Setters
    public void setName(W3Name name) {
        this.name = name;
    }

    public void setLevel(String level) {
        if ("Beginner".equals(level) ||
            "Intermediate".equals(level) ||
            "Advanced".equals(level)) {

            this.level = level;

        } else {
            throw new IllegalArgumentException(
                "Invalid competitor level."
            );
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Method Overriding
    public double getOverallScore() {
        return 0.0;
    }

    // Method Overloading: Average
    public double getOverallScore(double[] scores) {

        double total = 0;

        for (double score : scores) {
            total += score;
        }

        return total / scores.length;
    }

    // Method Overloading: Weighted Average
    public double getOverallScore(double[] scores, double[] weights) {

        if (scores.length != weights.length || scores.length == 0) {
            throw new IllegalArgumentException(
                "Invalid scores or weights."
            );
        }

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {
            total += scores[i] * weights[i];
            totalWeight += weights[i];
        }

        if (totalWeight == 0) {
            throw new IllegalArgumentException(
                "Total weight cannot be zero."
            );
        }

        return total / totalWeight;
    }
}
