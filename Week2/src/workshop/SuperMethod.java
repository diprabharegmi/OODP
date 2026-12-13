package workshop;

class MethodVehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class MethodCar extends MethodVehicle {

    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class SuperMethod {
    public static void main(String[] args) {

        MethodCar car = new MethodCar();
        car.start();

    }
}