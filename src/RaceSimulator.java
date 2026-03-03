import java.util.List;
import java.util.ArrayList;


class RaceSimulator {
    private List<Vehicle> participants = new ArrayList<>();
    private PitStopStrategy pitStopStrategy;

    public void addParticipant(Vehicle vehicle) {
        participants.add(vehicle);
    }

    public void setPitStopStrategy(PitStopStrategy strategy) {
        this.pitStopStrategy = strategy;
    }

    public void simulateLap(int lapNumber) {
        System.out.println("\n🏁 КРУГ " + lapNumber);

        for (Vehicle vehicle : participants) {
            System.out.print(vehicle.model + " (скорость: " +
                    vehicle.getMaxSpeed() + " км/ч, двигатель: " +
                    vehicle.getEngineType() + ") ");

            if (vehicle.canRace()) {
                vehicle.accelerate(50);
                if (vehicle.fuelLevel < 20) {
                    pitStopStrategy.executePitStop(vehicle);
                }
            } else {
                System.out.print("🔥 Остановлен (топливо кончилось)");
                participants.remove(vehicle);
            }
            System.out.println();
        }
    }
}
