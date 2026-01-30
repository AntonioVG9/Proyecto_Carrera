import java.util.Scanner;
public class Race {
    private Car[] cars;
    private int totalKm;


    public Race(Car[] cars) {
        // Guardar coches y vueltas
        this.cars = cars;
        this.totalKm = 20 + (int)(Math.random() * 31);
    }


    public void sortCarsByKm(){
        for (int i = 0; i < cars.length-1; i++) {

            for (int j = i+1; j < cars.length; j++) {
                if (cars[i].getKm() < cars[j].getKm()) {
                    Car temp = cars[i];
                    cars[i] = cars[j];
                    cars[j] = temp;
                }
            }


        }
    }


    public Car[] startRace(){
        for (Car car : cars) {
            car.resetKm();
        }
        // Simulación de la carrera
        System.out.println("Que empiece la carrera!!!");
        System.out.println("Esta carrera tendrá una longitud de "+ totalKm+" km.");
        boolean raceFinished = false;

        while(!raceFinished){
            for (Car car : cars) {

                int lapCounter = 1+(int)(Math.random() * 3);
                car.addKilometers(lapCounter);

                // Mostrar progreso
                System.out.println(
                        car.getTeam() + " avanza "+ "km (total: "+ car.getKm()+ " km"
                );

                // Comprobar si el coche llega a la meta
                if ( car.getKm() >= totalKm){
                    System.out.println(car.getTeam() + " Ha llegado en primer lugar a la meta!!!");
                    raceFinished = true;
                    break;
                }


            }
            System.out.println(); // Espacio entre interacciones




        }
        sortCarsByKm();

        return cars;
    }



}
