import java.util.Scanner;
import java.util.InputMismatchException;

public class Program19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter an integer: ");
            try {
                num = sc.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Thats not a integer, try again");
                sc.next();
            }
        }
        System.out.println("You entered: " + num);
    }
}
