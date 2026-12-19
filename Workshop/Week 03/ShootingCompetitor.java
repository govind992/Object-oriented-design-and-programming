public class ShootingCompetitor extends Competitor {
    private String weaponType;

    public ShootingCompetitor(int id, Name name, String level, String country, int[] scores, String weaponType) {
        super(id, name, level, country, scores);
        this.weaponType = weaponType;
    }

    public String getWeaponType() { return weaponType; }

    public void calibrateTarget() {
        System.out.println(getName() + " sets up the target for " + weaponType);
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Shooting, Weapon: " + weaponType;
    }
}
