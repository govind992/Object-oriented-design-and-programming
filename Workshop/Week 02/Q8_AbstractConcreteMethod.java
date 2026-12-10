abstract class Appliance {
    public void turnOn() {
        System.out.println("Appliance turned on.");
    }

    public abstract void operate();
}

class WashingMachine extends Appliance {
    @Override
    public void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class Q8_AbstractConcreteMethod {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();
        wm.turnOn();
        wm.operate();
    }
}
