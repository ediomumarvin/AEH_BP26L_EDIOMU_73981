package pl.pp;

public interface FuelType {
    String getFuelType();
}
class Diesel implements FuelType {

    public String getFuelType() {
        return "Diesel";
    }
}
class Gasoline implements FuelType {

    public String getFuelType() {
        return "Gasoline";
    }
}
class Electric implements FuelType {

    public String getFuelType() {
        return "Electric";
    }
}
abstract class Vehicle {

    protected String registrationNumber;
    protected String vinNumber;
    protected String color;
    protected double price;
    protected double fuelConsumption;
    protected double fuelLevel;
    protected double mileage;

    protected FuelType fuelType;

    public Vehicle(String registrationNumber,
                   String vinNumber,
                   String color,
                   double price,
                   double fuelConsumption,
                   double fuelLevel,
                   double mileage,
                   FuelType fuelType) {

        this.registrationNumber = registrationNumber;
        this.vinNumber = vinNumber;
        this.color = color;
        this.price = price;
        this.fuelConsumption = fuelConsumption;
        this.fuelLevel = fuelLevel;
        this.mileage = mileage;
        this.fuelType = fuelType;
    }

    public void drive(double distance) {
        mileage += distance;
        System.out.println(registrationNumber +
                " drove " + distance + " km");
    }

    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(registrationNumber +
                " refueled by " + amount);
    }
}
class PassengerCar extends Vehicle {

    private int numberOfDoors;

    public PassengerCar(String registrationNumber,
                        String vinNumber,
                        String color,
                        double price,
                        double fuelConsumption,
                        double fuelLevel,
                        double mileage,
                        FuelType fuelType,
                        int numberOfDoors) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage, fuelType);

        this.numberOfDoors = numberOfDoors;
    }
}
class Truck extends Vehicle {

    private double loadCapacity;

    public Truck(String registrationNumber,
                 String vinNumber,
                 String color,
                 double price,
                 double fuelConsumption,
                 double fuelLevel,
                 double mileage,
                 FuelType fuelType,
                 double loadCapacity) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage, fuelType);

        this.loadCapacity = loadCapacity;
    }
}
class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String registrationNumber,
                      String vinNumber,
                      String color,
                      double price,
                      double fuelConsumption,
                      double fuelLevel,
                      double mileage,
                      FuelType fuelType,
                      boolean hasSidecar) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage, fuelType);

        this.hasSidecar = hasSidecar;
    }
}
class ConstructionEquipment extends Vehicle {

    private int hoursWorked;

    public ConstructionEquipment(String registrationNumber,
                                 String vinNumber,
                                 String color,
                                 double price,
                                 double fuelConsumption,
                                 double fuelLevel,
                                 double mileage,
                                 FuelType fuelType,
                                 int hoursWorked) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage, fuelType);

        this.hoursWorked = hoursWorked;
    }
}
class RentalTest {

    public static void main(String[] args) {

        PassengerCar car =
                new PassengerCar(
                        "WA12345",
                        "VIN001",
                        "Red",
                        50000,
                        7.5,
                        40,
                        10000,
                        new Gasoline(),
                        4
                );

        Truck truck =
                new Truck(
                        "WB67890",
                        "VIN002",
                        "White",
                        120000,
                        15,
                        80,
                        50000,
                        new Diesel(),
                        12000
                );

        Motorcycle bike =
                new Motorcycle(
                        "WC11111",
                        "VIN003",
                        "Black",
                        20000,
                        4,
                        10,
                        8000,
                        new Gasoline(),
                        false
                );

        ConstructionEquipment machine =
                new ConstructionEquipment(
                        "WD22222",
                        "VIN004",
                        "Yellow",
                        300000,
                        25,
                        100,
                        2000,
                        new Diesel(),
                        600
                );

        car.drive(100);
        car.refuel(20);

        truck.drive(200);
        truck.refuel(50);

        bike.drive(50);

        machine.drive(30);

        System.out.println(car.fuelType.getFuelType());
        System.out.println(truck.fuelType.getFuelType());
        System.out.println(bike.fuelType.getFuelType());
        System.out.println(machine.fuelType.getFuelType());
    }
}