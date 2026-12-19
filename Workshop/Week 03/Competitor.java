public class Competitor {
    private final int competitorID;   // final so it can't be changed later
    private Name name;
    private String level;
    private String country;
    private int[] scores;

    public Competitor(int competitorID, Name name, String level, String country, int[] scores) {
        // id can't be negative
        if (competitorID < 0) {
            throw new IllegalArgumentException("ID cannot be negative");
        }
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores;
    }

    // getters
    public int getCompetitorID() { return competitorID; }
    public Name getName() { return name; }
    public String getLevel() { return level; }
    public String getCountry() { return country; }
    public int[] getScores() { return scores; }

    // setters (no setter for id because it is final)
    public void setName(Name name) { this.name = name; }
    public void setCountry(String country) { this.country = country; }
    public void setScores(int[] scores) { this.scores = scores; }

    public void setLevel(String level) {
        // only these 3 levels are allowed
        if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Level must be Beginner, Intermediate or Advanced");
        }
    }

    // normal overall score, just uses the average
    public double getOverallScore() {
        return getOverallScore(scores);
    }

    // overloaded - average of scores
    public double getOverallScore(int[] scores) {
        int total = 0;
        for (int s : scores) {
            total = total + s;
        }
        return (double) total / scores.length;
    }

    // overloaded - weighted average, weight depends on level
    public double getOverallScore(int[] scores, boolean weighted) {
        double avg = getOverallScore(scores);
        if (!weighted) {
            return avg;
        }
        double weight = 1.5;
        if (level.equals("Beginner")) {
            weight = 1.0;
        } else if (level.equals("Intermediate")) {
            weight = 1.25;
        }
        return avg * weight;
    }

    public String getFullDetails() {
        return "ID: " + competitorID + ", Name: " + name + ", Level: " + level
                + ", Country: " + country + ", Score: " + String.format("%.2f", getOverallScore());
    }
}
