import java.io.*;

public class Program21 {
    public static void main(String[] args) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("data.txt"));
            System.out.println(br.readLine());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                    System.out.println("File closed");
                }
            } catch (IOException e) {
                System.out.println("Error while closing");
            }
        }
    }
}
