// calling a child method using a parent reference, this gives an error
public class UpcastErrorDemo {
    public static void main(String[] args) {
        Competitor c = new ArcheryCompetitor(1, new Name("Sita", "Rai"), "Advanced", "Nepal", new int[]{8, 9}, "Recurve");
        System.out.println(c.getBowType());
    }
}
