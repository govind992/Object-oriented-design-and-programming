import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // question 1 - create object and update the allowed fields
        System.out.println("--- Q1 ---");
        Competitor comp = new Competitor(101, new Name("Ram", "Sah"), "Beginner", "Nepal", new int[]{60, 70, 80});
        System.out.println(comp.getFullDetails());
        comp.setCountry("India");
        comp.setLevel("Intermediate");
        comp.setName(new Name("Ramesh", "Sah"));
        System.out.println(comp.getFullDetails());

        // question 2 - validation
        System.out.println("\n--- Q2 ---");
        try {
            comp.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            Competitor bad = new Competitor(-5, new Name("Bad", "Id"), "Beginner", "Nepal", new int[]{1});
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // question 3 - Name is immutable
        System.out.println("\n--- Q3 ---");
        Name n = new Name("Sita", "Rai");
        System.out.println(n);
        // n.firstName = "Gita";  -> error, it is private and final
        // n.setFirstName("Gita"); -> error, there is no setter
        System.out.println(n + " (still same, can't be changed)");

        // question 4 and 5 - polymorphism
        System.out.println("\n--- Q4 and Q5 ---");
        int[] scores = {70, 80, 90};
        Competitor c = new AdvancedCompetitor(201, new Name("Hari", "Karki"), "Nepal", scores);
        System.out.println(c.getOverallScore());   // runs the AdvancedCompetitor version

        Competitor[] all = {
            new BeginnerCompetitor(1, new Name("A", "One"), "Nepal", scores),
            new IntermediateCompetitor(2, new Name("B", "Two"), "Nepal", scores),
            new AdvancedCompetitor(3, new Name("C", "Three"), "Nepal", scores)
        };
        for (Competitor x : all) {
            System.out.println(x.getLevel() + ": " + x.getOverallScore());
        }
        System.out.println("Average: " + c.getOverallScore(scores));
        System.out.println("Weighted average: " + c.getOverallScore(scores, true));

        // question 6 - final id
        System.out.println("\n--- Q6 ---");
        System.out.println("ID is " + c.getCompetitorID() + ", can't change it (see compile_errors folder)");

        // question 7 - final method
        System.out.println("\n--- Q7 ---");
        CompetitionRulesSub rules = new CompetitionRulesSub();
        rules.displayRules();
        rules.displayExtra();

        // question 8 - upcasting
        System.out.println("\n--- Q8 ---");
        Competitor up = new AdvancedCompetitor(301, new Name("Gita", "Thapa"), "Nepal", scores);
        System.out.println(up.getOverallScore());
        // up.extraTraining();  -> error, Competitor doesn't have this method

        // question 9
        System.out.println("\n--- Q9 ---");
        Competitor archer = new ArcheryCompetitor(401, new Name("Sita", "Rai"), "Advanced", "Nepal", new int[]{85, 90}, "Recurve");
        System.out.println(archer.getOverallScore());
        // archer.getBowType();  -> error, cannot find symbol

        // question 10 - list of competitors
        System.out.println("\n--- Q10 ---");
        ArrayList<Competitor> list = new ArrayList<Competitor>();
        list.add(new ArcheryCompetitor(501, new Name("Arjun", "Gurung"), "Advanced", "Nepal", new int[]{88, 92, 95}, "Compound"));
        list.add(new EsportsCompetitor(502, new Name("Binod", "Shrestha"), "Intermediate", "India", new int[]{70, 75, 80}, "Valorant"));
        list.add(new ShootingCompetitor(503, new Name("Chandra", "Rana"), "Beginner", "Bhutan", new int[]{55, 60, 65}, "Air Rifle"));
        for (Competitor x : list) {
            System.out.println(x.getFullDetails());
        }

        // question 11 - downcasting
        System.out.println("\n--- Q11 ---");
        ((AdvancedCompetitor) up).extraTraining();

        // question 12 - instanceof
        System.out.println("\n--- Q12 ---");
        for (Competitor x : list) {
            if (x instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) x).shootArrow();
            } else if (x instanceof EsportsCompetitor) {
                System.out.println(x.getName() + " plays " + ((EsportsCompetitor) x).getGamePlayed());
            } else if (x instanceof ShootingCompetitor) {
                ((ShootingCompetitor) x).calibrateTarget();
            }
        }

        // question 13
        System.out.println("\n--- Q13 ---");
        Competitor gamer = new EsportsCompetitor(601, new Name("Dipesh", "Magar"), "Advanced", "Nepal", new int[]{90, 95}, "Dota 2");
        if (gamer instanceof EsportsCompetitor) {
            EsportsCompetitor e = (EsportsCompetitor) gamer;
            System.out.println("Game: " + e.getGamePlayed());
        }

        // question 14 - wrong downcast
        System.out.println("\n--- Q14 ---");
        Competitor realArcher = new ArcheryCompetitor(701, new Name("Eshan", "Lama"), "Beginner", "Nepal", new int[]{50, 60}, "Longbow");
        try {
            EsportsCompetitor wrong = (EsportsCompetitor) realArcher;
            System.out.println(wrong.getGamePlayed());
        } catch (ClassCastException e) {
            System.out.println("ClassCastException caught: " + e.getMessage());
        }
    }
}
