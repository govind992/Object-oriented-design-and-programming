class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Program17 {
    static double balance = 5000;

    static void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance = balance - amount;
        System.out.println("Remaining balance: " + balance);
    }

    public static void main(String[] args) {
        // checked (custom)
        try {
            withdraw(2000);
            withdraw(10000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        // unchecked, no throws needed
        try {
            int[] a = new int[2];
            a[2] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked: " + e.getMessage());
        }
    }
}
