class FullServicePitStop implements PitStopStrategy {
    @Override
    public void executePitStop(Vehicle vehicle) {
        if (vehicle instanceof Repairable) {
            ((Repairable) vehicle).repair();
        }
        System.out.println("🔧 Полное обслуживание (15 сек)");
    }
}
