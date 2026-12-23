public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
    super(brand, year);
    this.capacity = capacity;
    this.numAxles = numAxles;
}

@Override
public void startEngine() {
    System.out.println(brand + " Truck diesel engine started with a deep rumble.");
}

@Override
public void stopEngine() {
    System.out.println(brand + " Truck engine turned off with air brakes hiss.");
}

@Override
public void displayInfo() {
    super.displayInfo();
    System.out.println("Type: Truck | Capacity: " + capacity + " tons | Axles: " + numAxles);
}
}