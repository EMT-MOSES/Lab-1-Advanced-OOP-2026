abstract class Vehicle {
    String accelerate;
    String stop;
    String fuellevel;
    public Vehicle(String accelerate, String stop, String fuellevel) {
        this.accelerate = accelerate;
        this.stop = stop;
        this.fuellevel = fuellevel;  
    }
    abstract void accelerate();
    abstract void accelerate(int speed);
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
        System.out.println("Sedan is starting ");
    }

    @Override
    public void Stop() {
        System.out.println("Sedan is stopping");
    }

    @Override
    public void FuelLevel() {
        System.out.println("Sedan fuel level: " + fuellevel);
    }
    
    @Override
    void accelerate() {
        System.out.println("Sedan accelerates ");
    }

    @Override
    void accelerate(int speed) {
        System.out.println(speed + " km/h.");
    }
}

class SportsCar extends Vehicle implements Automobile {
    public SportsCar(String accelerate, String stop, String fuellevel) {
        super(accelerate, stop, fuellevel);
    }

    @Override
    public void Start() {
        System.out.println("SportsCar starts");
    }

    @Override
    public void Stop() {
        System.out.println("stop.");
    }

    @Override
    public void FuelLevel() {
        System.out.println(fuellevel);
    }
    
    @Override
    void accelerate() {
        System.out.println("SportsCar accelerates");
    }
    
    @Override
    void accelerate(int speed) {
        System.out.println(speed + " km/h!");
    }
}
public class Main {
    public static void main(String[] args) {
        Sedan mySedan = new Sedan("Fast", "Smooth", "85%");
        
        mySedan.Start();
        mySedan.FuelLevel();
        mySedan.accelerate();
        mySedan.accelerate(100);
        mySedan.accelerate(60);
        mySedan.Stop();
    }
}
