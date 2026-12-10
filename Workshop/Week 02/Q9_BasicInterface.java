interface Runnable {
    void run();
}

class Car implements Runnable {
    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Q9_BasicInterface {
    public static void main(String[] args) {
        Car car = new Car();
        car.run();
    }
}
