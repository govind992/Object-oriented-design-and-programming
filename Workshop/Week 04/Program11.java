public class Program11 {
    public static void main(String[] args) {
        try {
            int data = 50 / 5;
            System.out.println(data);
        } catch (ArithmeticException e) {
            System.out.println(e);
        } finally {
            System.out.println("finally block is always excuted");
        }

        try {
            int data = 50 / 0;
        } catch (ArithmeticException e) {
            System.out.println(e);
        } finally {
            System.out.println("finally block is always excuted");
        }
    }
}
