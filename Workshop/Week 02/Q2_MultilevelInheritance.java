class Person {
    public void displayInfo() {
        System.out.println("Person info displayed.");
    }
}

class Employee extends Person {
    public void displayRole() {
        System.out.println("Employee role displayed.");
    }
}

class Manager extends Employee {
    public void displayDepartment() {
        System.out.println("Manager department displayed.");
    }
}

public class Q2_MultilevelInheritance {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}
