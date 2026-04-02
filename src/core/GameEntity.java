package core;

/**
 * Clase Base Absoluta (POO: Herencia).
 * Todos los elementos interactivos o personajes en el juego heredarán de aquí.
 */
public abstract class GameEntity {
    protected String entityName; // Encapsulamiento: protected (accesible aquí y en clases hijas)

    public GameEntity(String name) {
        this.entityName = name;
    }

    public String getEntityName() {
        return entityName; // Propiedad pública tipo lectura (Encapsulamiento)
    }

    public void setEntityName(String name) {
        this.entityName = name;
    }

    // Método virtual (POO: Polimorfismo) que puede ser sobreescrito por las clases hijas
    public void initialize() {
        System.out.println("Iniciando entidad base: " + entityName);
    }
}
