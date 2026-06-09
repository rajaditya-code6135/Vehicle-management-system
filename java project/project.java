
class Vehicle {
    protected String vehicleNumber;
    protected String brand;
    protected double rentPerDay;

    // Constructor
    public Vehicle(String vehicleNumber, String brand, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    // Method to calculate rent
    public double calculateRent(int days) {
        return rentPerDay * days;
    }

    // Display details
    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per Day: " + rentPerDay);
    }
}

// Car Class (Inheritance + Method Overriding)
class Car extends Vehicle {

    public Car(String vehicleNumber, String brand, double rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        double extraCharge = 200; // extra for car
        return (rentPerDay + extraCharge) * days;
    }
}

// Bike Class (Inheritance + Method Overriding)
class Bike extends Vehicle {

    public Bike(String vehicleNumber, String brand, double rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        double discount = 50; // discount for bike
        return (rentPerDay - discount) * days;
    }
}

// Main Class
public class VehicleRentalSystem {
    public static void main(String[] args) {

        // Polymorphism
        Vehicle v1 = new Car("CG04AB1234", "Hyundai", 1000);
        Vehicle v2 = new Bike("CG04XY5678", "Honda", 300);

        int days = 3;

        System.out.println("===== CAR DETAILS =====");
        v1.displayDetails();
        System.out.println("Total Rent: " + v1.calculateRent(days));

        System.out.println("\n===== BIKE DETAILS =====");
        v2.displayDetails();
        System.out.println("Total Rent: " + v2.calculateRent(days));
    }
}