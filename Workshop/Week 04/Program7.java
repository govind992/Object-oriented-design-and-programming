public class Program7 {
    public static void main(String[] args) {
        String[] values = {"10", "0", "hello"};

        for (int i = 0; i <= values.length; i++) {
            try {
                int n = Integer.parseInt(values[i]);
                System.out.println(100 / n);
            } catch (ArithmeticException e) {
                System.out.println("Divide by zero");
            } catch (NumberFormatException e) {
                System.out.println("Not a number");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("No more elements in array");
            } catch (Exception e) {
                System.out.println("Something went wrong");
            }
        }
    }
}
