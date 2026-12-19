public class ArcheryCompetitor extends Competitor {
    private String bowType;

    public ArcheryCompetitor(int id, Name name, String level, String country, int[] scores, String bowType) {
        super(id, name, level, country, scores);
        this.bowType = bowType;
    }

    public String getBowType() { return bowType; }

    public void shootArrow() {
        System.out.println(getName() + " shoots an arrow with a " + bowType + " bow");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Archery, Bow: " + bowType;
    }
}
