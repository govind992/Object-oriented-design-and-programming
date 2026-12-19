// trying to change the final id, this gives an error
public class FinalIdDemo {
    public static void main(String[] args) {
        Competitor c = new Competitor(1, new Name("Ram", "Sah"), "Beginner", "Nepal", new int[]{5, 6});
        c.competitorID = 99;
    }
}
