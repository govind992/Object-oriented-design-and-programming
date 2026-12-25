public class Program20 {
    static void readValue() throws Exception {
        try {
            Integer.parseInt("xyz");
        } catch (NumberFormatException e) {
            throw new Exception("Could not read the value", e);
        }
    }

    public static void main(String[] args) {
        try {
            readValue();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
