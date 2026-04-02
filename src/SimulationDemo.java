import core.GameManager;
import rpg.Bully;
import rpg.Player;
import rpg.Victim;
import java.util.Scanner;

/**
 * Este script es una demostración en consola para ejecutar la lógica de 
 * Programación Orientada a Objetos en Java sin necesidad de motor gráfico.
 */
public class SimulationDemo {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO SIMULACIÓN DE POO (JAVA) ---");

        // 1. Instanciamos el Sujeto del Patrón Observer (Game Manager)
        GameManager gm = new GameManager();

        // 2. Instanciamos las clases polimórficas y el jugador
        Player elJugador = new Player();
        elJugador.initialize();

        Bully elBully = new Bully();
        Victim laVictima = new Victim();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\nBienvenido al colegio. Eres " + elJugador.getEntityName());
        
        while(running) {
            System.out.println("\n==== MENÚ PRINCIPAL ====");
            System.out.println("Moral global del colegio (GameManager): " + gm.getCurrentMorale());
            System.out.println("1. Moverse por los pasillos");
            System.out.println("2. Interactuar con " + elBully.getEntityName());
            System.out.println("3. Interactuar con " + laVictima.getEntityName());
            System.out.println("4. Salir del juego");
            System.out.print("Elige una opción: ");
            
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    elJugador.handleMovement(1, 0); // simular avance a la derecha
                    break;
                case "2":
                    System.out.println("\n---> Interacción con el Acosador:");
                    elBully.interact(gm);
                    break;
                case "3":
                    System.out.println("\n---> Interacción con la Víctima:");
                    laVictima.interact(gm);
                    break;
                case "4":
                    System.out.println("Saliendo de la simulación...");
                    running = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }
        
        System.out.println("\nResultado de la Moral Final del colegio: " + gm.getCurrentMorale());
        scanner.close();
    }
}
