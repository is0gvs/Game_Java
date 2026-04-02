package rpg;

import core.GameManager;

/**
 * El antagonista en la fase de exploración.
 * Hereda de NPC (Polimorfismo en la Interacción).
 */
public class Bully extends NPC {
    private int aggressionLevel = 10;

    public Bully() {
        super("El Bravucón", 80);
    }

    // Sobreescribimos Interact para que el Bully tenga un comportamiento agresivo (POO: Polimorfismo)
    @Override
    public void interact(GameManager gm) {
        speak("¿Qué miras? ¡No te metas en lo que no te importa!");
        
        if (gm != null) {
            gm.deductMorale(aggressionLevel);
        } else {
            System.err.println("Falta el GameManager.");
        }
    }
}
