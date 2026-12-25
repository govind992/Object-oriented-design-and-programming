public class Program12 {
    static int test1() {
        try {
            return 10;
        } finally {
            System.out.println("finally runs after return in try");
        }
    }

    static int test2() {
        try {
            int x = 1 / 0;
            return x;
        } catch (ArithmeticException e) {
            return -1;
        } finally {
            System.out.println("finally runs after return in catch");
        }
    }

    public static void main(String[] args) {
        System.out.println(test1());
        System.out.println(test2());
    }
}
