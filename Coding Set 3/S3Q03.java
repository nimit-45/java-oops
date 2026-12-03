class Vehicle {
    double calculateRent(int days) {
        return days * 1000.0;
    }
}

class Car extends Vehicle {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + days * 500.0;
    }
}

class LuxuryCar extends Car {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + days * 1500.0;
    }
}

public class S3Q03 {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Vehicle(), new Car(), new LuxuryCar() };
        for (Vehicle vehicle : vehicles)
            System.out.println(vehicle.getClass().getSimpleName() + " rent for 3 days: " + vehicle.calculateRent(3));
    }
}
