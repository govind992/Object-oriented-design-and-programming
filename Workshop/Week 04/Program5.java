import java.io.*;

public class Program5 {
    public static void main(String[] args) {
        // checked, compiler forces us to handle
        try {
            FileReader fr = new FileReader("notfound.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        // unchecked
        try {
            String name = null;
            name.toUpperCase();
        } catch (NullPointerException e) {
            System.out.println("Unchecked exception: NullPointerException");
        }
    }
}
