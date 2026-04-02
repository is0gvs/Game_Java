package core;

/**
 * Interfaz para el sujeto que será observado (Ej: GameManager).
 */
public interface ISubject {
    void attach(IObserver observer);
    void detach(IObserver observer);
    void notifyObservers();
}
