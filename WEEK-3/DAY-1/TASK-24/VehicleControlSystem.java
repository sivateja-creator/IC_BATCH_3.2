interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}

class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car started using the ignition key.");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped using the brake.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car is accelerating smoothly.");
    }
}

class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike started using the self-start button.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped using the hand brake.");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike is accelerating quickly.");
    }
}

class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric Scooter powered ON.");
    }

    @Override
    public void stop() {
        System.out.println("Electric Scooter stopped using regenerative braking.");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric Scooter is accelerating silently.");
    }
}

public class VehicleControlSystem {

    public static void main(String[] args) {

        System.out.println("VEHICLE CONTROL SYSTEM");

        VehicleControl car = new Car();

        System.out.println("\n--- CAR ---");
        car.start();
        car.accelerate();
        car.stop();

        VehicleControl bike = new Bike();

        System.out.println("\n--- BIKE ---");
        bike.start();
        bike.accelerate();
        bike.stop();

        VehicleControl scooter = new ElectricScooter();

        System.out.println("\n--- ELECTRIC SCOOTER ---");
        scooter.start();
        scooter.accelerate();
        scooter.stop();
    }
}