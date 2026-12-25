public class Program14 {
    public static void main(String[] args) {
        try {
            String str = "12a";
            int n = Integer.parseInt(str);
            System.out.println(10 / n);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
