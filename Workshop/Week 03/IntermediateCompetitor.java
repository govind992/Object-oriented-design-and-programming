public class IntermediateCompetitor extends Competitor {
    public IntermediateCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    // 10% bonus on the average
    @Override
    public double getOverallScore() {
        double score = super.getOverallScore() * 1.1;
        if (score > 100) {
            score = 100;
        }
        return score;
    }
}
