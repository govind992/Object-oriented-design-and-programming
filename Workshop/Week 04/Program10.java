public class Program10 {
    static void checkDivide(int a, int b) throws Exception {
        if (b == 0) {
            throw new Exception("b cannot be zero");
        }
        System.out.println("Answer: " + a / b);
    }

    public static void main(String[] args) {
        try {
            checkDivide(20, 4);
            checkDivide(20, 0);
        } catch (Exception e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}
