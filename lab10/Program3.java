package lab10;

abstract class Vehicle {
    abstract void startEngine();
    abstract void stopEngine();
}

class Car extends Vehicle {
    String model;
    Car (String model) {
        this.model = model;
    }
    void startEngine() {
        System.out.println("Starting the engine of : " + model);
    }

    void stopEngine() {
        System.out.println("Engine stopped.");
    }
}

class Motorcycle extends Vehicle {
    String model;
    Motorcycle (String model) {
        this.model = model;
    }
    void startEngine() {
        System.out.println("Starting the engine of : " + model);
    }

    void stopEngine() {
        System.out.println("Engine stopped.");
    }
}
public class Program3 {
    public static void main(String[] args) {
        Car c1 = new Car("Ferrari 250TR");
        Motorcycle m1 = new Motorcycle("Bullet");

        c1.startEngine();
        c1.stopEngine();

        m1.startEngine();
        m1.stopEngine();
    }
}
