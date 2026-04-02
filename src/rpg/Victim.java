package rpg;

import core.GameManager;

/**
 * El estudiante que necesita ayuda en los pasillos.
 */
public class Victim extends NPC {
    private int gratitudeLevel = 15;

    public Victim() {
        super("Estudiante Victima", 20);
    }

    // Sobreescribimos Interact para la Víctima (POO: Polimorfismo)
    @Override
    public void interact(GameManager gm) {
        speak("Gracias por acercarte... la estoy pasando mal.");
        
        if (gm != null) {
            gm.addMorale(gratitudeLevel);
            changeMorale(20); 
        }
    }
}
