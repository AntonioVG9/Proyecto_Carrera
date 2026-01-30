import java.util.Scanner;
import java.util.Scanner;

public class Championship {

    private int totalRaces;
    private Car[] cars;
    private int currentRace;

    public Championship(int totalRaces, Car[] cars) {
        this.totalRaces = totalRaces;
        this.cars = cars;
        this.currentRace = 1;
    }

    public int getTotalRaces() {
        return totalRaces;
    }

    public int getCurrentRace() {
        return currentRace;
    }

    public Car[] getCars() {
        return cars;
    }

    // ==========================
    // ASIGNAR PUNTOS POR CARRERA
    // ==========================
    private void assignPoints(Car[] classification) {
        for (int i = 0; i < classification.length; i++) {
            int points;

            if (i == 0) points = 10;
            else if (i == 1) points = 8;
            else if (i == 2) points = 6;
            else points = 0;

            classification[i].addPoints(points);
        }
    }

    // ==========================
    // MOSTRAR RESULTADOS DE CARRERA
    // ==========================
    private void showRaceResults(Car[] classification) {
        System.out.println("=== CARRERA " + currentRace + " ===");

        for (int i = 0; i < classification.length; i++) {
            int points;

            if (i == 0) points = 10;
            else if (i == 1) points = 8;
            else if (i == 2) points = 6;
            else points = 0;

            System.out.println(
                    (i + 1) + "º - " +
                            classification[i].getTeam() +
                            " [" + points + " puntos]"
            );
        }
    }

    // ==========================
    // ORDENAR POR PUNTOS (GENERAL)
    // ==========================
    private void sortCarsByPoints() {
        for (int i = 0; i < cars.length - 1; i++) {
            for (int j = i + 1; j < cars.length; j++) {
                if (cars[j].getPoints() > cars[i].getPoints()) {
                    Car temp = cars[i];
                    cars[i] = cars[j];
                    cars[j] = temp;
                }
            }
        }
    }

    // ==========================
    // CLASIFICACIÓN GENERAL
    // ==========================
    private void showGeneralClassification() {
        sortCarsByPoints();

        System.out.println("=== CLASIFICACIÓN GENERAL ===");
        for (int i = 0; i < cars.length; i++) {
            System.out.println(
                    (i + 1) + "º " +
                            cars[i].getTeam() +
                            " - " +
                            cars[i].getPoints() +
                            " puntos"
            );
        }
    }

    // ==========================
    // INICIO DEL CAMPEONATO
    // ==========================
    public void startChampionship() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Comienza el campeonato!!!");
        System.out.println("Total de carreras: " + totalRaces);
        System.out.println("Que gane el mejor!!!");

        while (currentRace <= totalRaces) {

            System.out.println("\nCarrera número: " + currentRace);

            Race race = new Race(cars);
            Car[] classification = race.startRace();

            assignPoints(classification);
            showRaceResults(classification);

            System.out.print("\n¿Deseas ver la clasificación general? (s/n): ");
            String answer = sc.next();

            if (answer.equalsIgnoreCase("s")) {
                showGeneralClassification();
            }

            currentRace++;
        }

        System.out.println("\n===== CLASIFICACIÓN FINAL =====");
        showGeneralClassification();
    }
}
