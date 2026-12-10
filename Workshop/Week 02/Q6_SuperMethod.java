class Vehicle {
    public void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    @Override
    public void start() {
        super.start();
        System.out.println("Car is starting...");
    }
}

public class Q6_SuperMethod {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}
