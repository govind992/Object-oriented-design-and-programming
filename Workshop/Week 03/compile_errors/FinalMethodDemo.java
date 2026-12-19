// overriding a final method, this gives an error
public class FinalMethodDemo extends CompetitionRules {
    @Override
    public void displayRules() {
        System.out.println("My own rules");
    }

    public static void main(String[] args) { }
}
