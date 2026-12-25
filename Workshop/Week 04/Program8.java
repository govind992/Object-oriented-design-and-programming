public class Program8 {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try");
            try {
                int a = 5 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: " + e.getMessage());
            }

            int[] num = {1, 2, 3};
            System.out.println(num[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: " + e.getMessage());
        }
    }
}
