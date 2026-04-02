package rpg;

import core.GameManager;
import interfaces.IInteractable;

/**
 * Personaje no jugable base.
 * Hereda de Character e implementa IInteractable (POO: Herencia con Interfaces).
 */
public abstract class NPC extends Character implements IInteractable {

    public NPC(String name, int initialMorale) {
        super(name, initialMorale);
    }

    // Método exigido por la interfaz IInteractable
    // Declarado para que tipos específicos de NPC reaccionen distinto (Polimorfismo)
    @Override
    public void interact(GameManager gm) {
        System.out.println("[" + getEntityName() + "] te mira pero no dice nada.");
    }
}
