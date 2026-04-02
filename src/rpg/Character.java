package rpg;

import core.GameEntity;

/**
 * Clase que representa a cualquier personaje vivo (Jugador o NPCs).
 * Hereda de GameEntity (POO: Herencia simple).
 */
public abstract class Character extends GameEntity {
    protected int morale; // Atributo protegido

    public Character(String name, int initialMorale) {
        super(name);
        this.morale = initialMorale;
    }

    // Propiedad pública de lectura
    public int getMorale() {
        return morale;
    }

    // Método virtual que puede cambiar la forma de moverse en el futuro (POO: Polimorfismo)
    public void move(int dirX, int dirY) {
        System.out.println(getEntityName() + " se ha movido en dirección X: " + dirX + " Y: " + dirY);
    }

    public void speak(String message) {
        System.out.println("[" + getEntityName() + "] dice: " + message);
    }

    // Método para modificar la moral interna del personaje de forma controlada (POO: Encapsulamiento)
    public void changeMorale(int amount) {
        this.morale += amount;
        
        // Clamp manual
        if (this.morale < 0) this.morale = 0;
        if (this.morale > 100) this.morale = 100;
        
        System.out.println(getEntityName() + " cambió su moral personal a " + this.morale);
    }
}
