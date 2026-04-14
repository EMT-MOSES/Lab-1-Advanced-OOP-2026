abstract class Vehicle {
    int speed;
    int fuelLevel;
    String brand;

    public Vehicle(String brand, int speed, int fuelLevel) {
        this.brand = brand;
        this.speed = speed;
        this.fuelLevel = fuelLevel;  
    }

    abstract void accelerate();
    abstract void stop();
}


class Motorcycle extends Vehicle implements Automobile {
    Motorcycle(String brand, int speed, int fuelLevel) {
        super(brand, speed, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 20;
        System.out.println(brand + " motorcycle accelerates to " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(brand + " motorcycle stops");
    }

    @Override
    public void Start() {
        System.out.println(brand + " motorcycle starts");
    }

    @Override
    public void Stop() {
        stop();
    }

    @Override
    public void FuelLevel() {
        System.out.println(brand + " motorcycle fuel level: " + fuelLevel + "%");
    }
}

class Bus extends Vehicle {
    Bus(String brand, int speed, int fuelLevel) {
        super(brand, speed, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 10;
        System.out.println(brand + " bus accelerates to " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(brand + " bus stops");
    }
}
