public class Program24 {
    public static void main(String[] args) {
        String[] data = {"25", "40", "abc", "0", "10"};
        int total = 0;
        int failed = 0;

        for (String d : data) {
            try {
                int n = Integer.parseInt(d);
                total += 1000 / n;
                System.out.println("Processed " + d);
            } catch (NumberFormatException e) {
                System.out.println("Skipping invalid data: " + d);
                failed++;
            } catch (ArithmeticException e) {
                System.out.println("Skipping zero");
                failed++;
            }
        }

        System.out.println("Total = " + total);
        System.out.println("Failed records = " + failed);
        System.out.println("Program completed without crashing");
    }
}
