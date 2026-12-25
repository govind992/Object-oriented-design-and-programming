class InvalidNameException extends Exception {
    InvalidNameException(String msg) { super(msg); }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String msg) { super(msg); }
}

public class Program23 {
    static void addStudent(String name, int marks) throws InvalidNameException, InvalidMarksException {
        if (name == null || name.isEmpty()) {
            throw new InvalidNameException("Name cannot be empty");
        }
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks: " + marks);
        }
        System.out.println(name + " added sucessfully");
    }

    public static void main(String[] args) {
        String[] names = {"Ram", "", "Sita"};
        int[] marks = {80, 70, 150};

        for (int i = 0; i < names.length; i++) {
            try {
                addStudent(names[i], marks[i]);
            } catch (InvalidNameException e) {
                System.out.println(e.getMessage());
            } catch (InvalidMarksException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
