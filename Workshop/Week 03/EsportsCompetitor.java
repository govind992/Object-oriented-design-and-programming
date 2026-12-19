public class EsportsCompetitor extends Competitor {
    private String gamePlayed;

    public EsportsCompetitor(int id, Name name, String level, String country, int[] scores, String gamePlayed) {
        super(id, name, level, country, scores);
        this.gamePlayed = gamePlayed;
    }

    public String getGamePlayed() { return gamePlayed; }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Esports, Game: " + gamePlayed;
    }
}
