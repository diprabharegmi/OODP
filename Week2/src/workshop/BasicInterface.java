package workshop;

interface Runnable {
    void run();
}

class BasicCar implements Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class BasicInterface {
    public static void main(String[] args) {

        BasicCar car = new BasicCar();
        car.run();

    }
}