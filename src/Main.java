public class Main {
    public static void main(String[] args) {
    Car car = new Car("Toyota Camry", 2023, 4, "Petrol");
    Motorcycle bike = new Motorcycle("Yamaha MT-07", 2022, false);
    Truck truck = new Truck("Volvo FH16", 2021, 20.5, 4);

    Driver driver1 = new Driver("Aruzhan Yerzhuman", "KZ-123456");
    Driver driver2 = new Driver("Dias Serik", "KZ-789012");

    car.setDriver(driver1);
    bike.setDriver(driver1);
    truck.setDriver(driver2);

    Vehicle[] vehicles = { car, bike, truck };

    System.out.println("=== Vehicle Management System ===\n");
    for (Vehicle v : vehicles) {
    if (v != null) {
    v.startEngine();
    v.displayInfo();
    v.displayAssignedDriver();
    v.stopEngine();
    System.out.println("----------------------------------");
}
}
}
}