package BehavioralPattern;

// 1. Strategy Interface
interface DriveStrategy {
    void drive();
}

// 2. Concrete Strategies
class NormalDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Normal drive capability");
    }
}

class SportsDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Sports drive capability");
    }
}

// 3. Context Class
class Vehicle {
    private DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        driveStrategy.drive();
    }
}

// 4. Vehicle Subclasses
class PassengerVehicle extends Vehicle {
    public PassengerVehicle() {
        super(new NormalDriveStrategy());
    }
}

class SportsVehicle extends Vehicle {
    public SportsVehicle() {
        super(new SportsDriveStrategy());
    }
}

class OffRoadVehicle extends Vehicle {
    public OffRoadVehicle() {
        super(new SportsDriveStrategy()); // Reuses SportsDriveStrategy
    }
}

// 5. Client / Main Class
public class Main3 {
    public static void main(String[] args) {
        Vehicle sportsCar = new SportsVehicle();
        sportsCar.drive();

        Vehicle passengerCar = new PassengerVehicle();
        passengerCar.drive();

        Vehicle offRoadCar = new OffRoadVehicle();
        offRoadCar.drive();
    }
}
