package core;

/**
 * Interfaz para las clases que mirarán pasivamente los eventos (Ej: Interfaz Gráfica de Usuario).
 */
public interface IObserver {
    void onMoraleUpdated(int currentMorale);
}
