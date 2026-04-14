abstract class Vehicle {
    String accelerate;
    String stop;
    String fuellevel;

    public Vehicle(String accelerate, String stop, String fuellevel) {
        this.accelerate = accelerate;
        this.stop = stop;
        this.fuellevel = fuellevel;  
    }
}

interface Automobile{
    void Start();
    void Stop();
    void FuelLevel();
}

class Sedan extends Vehicle implements Automobile {
    public Sedan(String accelerate, String stop, String fuellevel) {
        super(accelerate, stop, fuellevel);
    }

    @Override
    public void Start() {
        System.out.println("Sedan");
    }

    @Override
    public void Stop() {
        System.out.println("Sedans.");
    }

    @Override
    public void FuelLevel() {
        System.out.println("Sedanss.");
    }
}

class SportsCar extends Vehicle implements Automobile {
    public SportsCar(String accelerate, String stop, String fuellevel) {
        super(accelerate, stop, fuellevel);
    }

    @Override
    public void Start() {
        System.out.println("SportsCar");
    }

    @Override
    public void Stop() {
        System.out.println("SportsCars.");
    }

    @Override
    public void FuelLevel() {
        System.out.println("Sports Car");
    }
}
