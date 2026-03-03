class FastPitStop implements PitStopStrategy {
    @Override
    public void executePitStop(Vehicle vehicle) {
        System.out.println("⚡ Быстрый пит-стоп (3 сек)");
        vehicle.fuelLevel = 100;
    }
}