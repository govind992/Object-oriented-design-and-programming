public class Program4 {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            try {
                if (i == 1) {
                    int x = 10 / 0;
                } else if (i == 2) {
                    int[] arr = new int[3];
                    arr[5] = 10;
                } else {
                    String s = null;
                    System.out.println(s.length());
                }
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic Exception occured");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array index is out of bound");
            } catch (NullPointerException e) {
                System.out.println("Null Pointer Exception occured");
            }
        }
    }
}
