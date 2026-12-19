public class BeginnerCompetitor extends Competitor {
    public BeginnerCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    // beginner gets just the average
    @Override
    public double getOverallScore() {
        return super.getOverallScore();
    }
}
