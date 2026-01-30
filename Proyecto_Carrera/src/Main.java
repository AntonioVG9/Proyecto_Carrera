import java.util.Scanner;
public class Main   {
    public static void main(String[] args) {
        // 1. Crear coches
        // 2. Mostrar estado inicial
        // 3. Ejecutar la carrera (más adelante)
        // 4. Mostrar resultados finales


        Scanner sc = new Scanner(System.in);

        // 1. preguntar número de coches

        System.out.println("¡Bienvenido a la Copa Pistón! ");
        System.out.println("¿Cuántos coches van a participar? ");
        int totalCars = sc.nextInt();
        sc.nextLine();

        // 2. Crear array de los coches

        Car[] cars = new Car[totalCars];

        // 3. Pedir el nombre de cada coche
        for (int i = 0; i < cars.length; i++) {
            System.out.println("Nombre del coche: "+ (i+1));
            String name = sc.nextLine();

            // 4. Crear coche y guardarlo

            cars[i] = new Car(name);

        }

        System.out.println("¿Cuántas carreras tendrá este campeonato?");
        int totalRaces = sc.nextInt();

        Championship championship = new Championship(totalRaces, cars);

        championship.startChampionship();



        sc.close();
    }


}
