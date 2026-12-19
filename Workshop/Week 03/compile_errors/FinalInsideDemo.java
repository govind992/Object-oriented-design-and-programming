// changing a final field again after the constructor, also an error
public class FinalInsideDemo {
    private final int competitorID;

    public FinalInsideDemo(int id) {
        this.competitorID = id;
    }

    public void change() {
        this.competitorID = 99;
    }

    public static void main(String[] args) { }
}
