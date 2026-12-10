class Animal {
    public Animal() {
        System.out.println("Animal created");
    }
}

class Dog extends Animal {
    public Dog() {
        super();
        System.out.println("Dog created");
    }
}

public class Q5_SuperConstructor {
    public static void main(String[] args) {
        Dog dog = new Dog();
    }
}
