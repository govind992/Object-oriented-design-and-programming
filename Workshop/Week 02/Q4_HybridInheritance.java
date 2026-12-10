interface Flyable {
    void fly();
}

class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Animal {
    public void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends Animal implements Flyable {
    @Override
    public void fly() {
        System.out.println("Eagle soars high in the sky.");
    }
}

public class Q4_HybridInheritance {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}
