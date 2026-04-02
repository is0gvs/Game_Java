package interfaces;

import core.GameManager;

/**
 * Interfaz que implementarán todos los objetos y personajes con los que el jugador pueda interactuar 
 * en el modo RPG (estudiantes, profesores, objetos).
 */
public interface IInteractable {
    // Método que se llamará cuando el jugador decida interactuar con la entidad
    // Recibe el GameManager para poder interactuar y modificar sus stats.
    void interact(GameManager gm);
}
