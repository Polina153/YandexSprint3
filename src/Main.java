public class Main {
    //1. ⭐ Добавить систему очков за круг и разные результаты каждого круга для каждого участника гонки
    //2. ⭐⭐ Сделать итоговую таблицу лидеров гонки
    //3. ⭐⭐⭐ Сделать рефакторинг кода

    public static void main(String[] args) {
        RaceSimulator simulator = new RaceSimulator();
        simulator.setPitStopStrategy(new FullServicePitStop());

        // Полиморфизм: разные типы в одной коллекции!
        Vehicle ferrari = new Formula1Car("Ferrari SF-26");
        Vehicle redbull = new Formula1Car("RedBull RB22");
        Vehicle mercedes = new Formula1Car("Mercedes W16");
        Formula1Car formula1Car = new Formula1Car("Tesla");
        formula1Car.activateTurbo();

        simulator.addParticipant(ferrari);
        simulator.addParticipant(redbull);
        simulator.addParticipant(mercedes);
        simulator.addParticipant(formula1Car);

        // Симуляция 3 кругов
        for (int lap = 1; lap <= 10; lap++) {
            simulator.simulateLap(lap);
        }
    }
}