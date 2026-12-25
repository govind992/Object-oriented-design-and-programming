public class Program1 {
    static void recurse() {
        recurse();
    }

    public static void main(String[] args) {
        try {
            int num = Integer.parseInt("abc");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
            System.out.println("Program can recover from this");
        }

        // catching Error only for demo
        try {
            recurse();
        } catch (Error e) {
            System.out.println("Error caught: " + e.getClass().getName());
            System.out.println("Errors are serious problems, we usualy dont handle them");
        }
    }
}
