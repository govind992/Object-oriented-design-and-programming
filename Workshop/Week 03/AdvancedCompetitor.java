public class AdvancedCompetitor extends Competitor {
    public AdvancedCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    // 20% bonus on the average
    @Override
    public double getOverallScore() {
        double score = super.getOverallScore() * 1.2;
        if (score > 100) {
            score = 100;
        }
        return score;
    }

    // only advanced competitors have this
    public void extraTraining() {
        System.out.println(getName() + " is doing extra training");
    }
}
