import java.io.IOException;

public class Program25 {
    // throw: actually throws the object
    static void checkNumber(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number is negative");
        }
        System.out.println("Number is ok");
    }

    // throws: only declares it
    static void openFile() throws IOException {
        throw new IOException("Unable to open file");
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            openFile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
