package interfaces;

/**
 * Interfaz para cualquier entidad que pueda recibir daño (físico o emocional)
 * Se utilizará principalmente en el modo Tower Defense.
 */
public interface IDamageable {

    // Propiedad de salud actual
    int getHealth();

    // Método para procesar el daño recibido
    void takeDamage(int amount);
}
