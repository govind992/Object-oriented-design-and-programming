public class Program16 {
    static void process() throws ArithmeticException {
        try {
            int x = 100 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Caught inside process, rethrowing...");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Caught again in main: " + e.getMessage());
        }
    }
}
