public class Car {
    private String team;
    private int km;
    private int points;


    public String getTeam() {
        return team;
    }

    public int getKm() {
        return km;
    }

    public int getPoints() {
        return points;
    }

    public Car(String team) {
        this.team = team;
        this.km = 0;
        this.points = 0;
    }

    public void addKilometers(int km) {
        // Aquí sumamos los km
    this.km += km;
    }

    public void resetKm() {
        this.km = 0;
    }


    public void addPoints(int points) {
        // Aquí vamos sumando los puntos
        this.points += points;
    }

    public void showInfo() {
        // Mostramos nombre, km y puntos

    }



}
