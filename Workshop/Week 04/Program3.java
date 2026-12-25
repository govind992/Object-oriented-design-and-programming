import java.io.IOException;

public class Program3 {
    /*
     Object
       -> Throwable
            -> Error (OutOfMemoryError, StackOverflowError)
            -> Exception
                 -> IOException, SQLException   (checked)
                 -> RuntimeException            (unchecked)
                      -> ArithmeticException
                      -> NullPointerException
                      -> ArrayIndexOutOfBoundsException
    */
    public static void main(String[] args) {
        try {
            throw new IOException("checked example");
        } catch (IOException e) {
            printParents(e);
        }

        try {
            int x = 5 / 0;
        } catch (ArithmeticException e) {
            printParents(e);
        }

        printParents(new StackOverflowError());
    }

    static void printParents(Throwable t) {
        Class c = t.getClass();
        while (c != null) {
            System.out.print(c.getSimpleName() + "  ");
            c = c.getSuperclass();
        }
        System.out.println();
    }
}
