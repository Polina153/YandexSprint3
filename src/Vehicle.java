abstract class Vehicle {
    protected String model;
    protected double fuelLevel;

    public Vehicle(String model, double initialFuel) {
        this.model = model;
        this.fuelLevel = initialFuel;
        System.out.println("🚗 Создан автомобиль: " + model);
    }

    // Абстрактные методы (обязаны реализовать!)
    abstract double getMaxSpeed();
    abstract String getEngineType();

    // Конкретные методы (с полиморфизмом)
    void accelerate(double distance) {
        fuelLevel -= distance/* * 0.1*/;
        System.out.println(model + " разогнался на " + distance + " км");
    }

    boolean canRace() {
        return fuelLevel > 0;
    }
}