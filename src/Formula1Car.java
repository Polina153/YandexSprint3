class Formula1Car extends Vehicle implements ElectricEngine, TurboEngine, Repairable {
    private double batteryLevel;
    private boolean turboActive;

    public Formula1Car(String model) {
        super(model, 100.0);  // Вызов родительского конструктора!
        this.batteryLevel = 80.0;
        this.turboActive = false;
        System.out.println("⚡ Формула: " + model + " готова к гонке!");
    }

    @Override
    public void accelerate(double distance) {
        super.accelerate(distance);
        batteryLevel -= 30;
        if (getBatteryLevel() <= 20) {
            charge();
        }

    }

    @Override
    public double getMaxSpeed() {
        return turboActive ? 380 : 320;
    }

    @Override
    public String getEngineType() {
        return "Гибридный V6 Turbo";
    }

    // Реализация интерфейсов
    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void charge() {
        batteryLevel = 100;
    }

    @Override
    public void activateTurbo() {
        turboActive = true;
    }

    @Override
    public boolean isTurboReady() {
        return batteryLevel > 20;
    }

    @Override
    public boolean needsRepair() {
        return fuelLevel < 10;
    }

    @Override
    public void repair() {
        fuelLevel = 100;
    }
}