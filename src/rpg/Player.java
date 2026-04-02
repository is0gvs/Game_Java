package rpg;

/**
 * Clase del Jugador principal.
 * Hereda de Character (POO: Herencia).
 */
public class Player extends Character {
    private int moveSpeed = 5;

    public Player() {
        super("Protagonista Estudiante", 50);
    }

    // Sobreescritura del método Initialize (POO: Polimorfismo / Override)
    @Override
    public void initialize() {
        super.initialize(); // Llama a la lógica de Initialize del padre (GameEntity)
        System.out.println("Jugador configurado y listo para explorar la escuela.");
    }

    // Para la demo de consola, esto es opcional pero demuestra el comportamiento
    public void handleMovement(int x, int y) {
        move(x * moveSpeed, y * moveSpeed);
    }
}
