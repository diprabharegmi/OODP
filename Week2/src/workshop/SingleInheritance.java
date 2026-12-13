package workshop;

class SingleVehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class SingleCar extends SingleVehicle {
    @Override
    void start() {
        System.out.println("Car started.");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {

        SingleCar car = new SingleCar();
        car.start();

    }
}

