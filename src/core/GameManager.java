package core;

import java.util.ArrayList;
import java.util.List;

/**
 * GameManager maneja el estado global del juego.
 * Utiliza el PATRÓN DE DISEÑO OBSERVER estrictamente.
 */
public class GameManager implements ISubject {
    private int currentMorale = 100;
    private boolean isInTowerDefenseMode = false;

    // Lista de objetos que "observan" a este GameManager (Patrón de Diseño Observer)
    private List<IObserver> observers = new ArrayList<>();

    public int getCurrentMorale() {
        return currentMorale;
    }

    public boolean getIsInTowerDefenseMode() {
        return isInTowerDefenseMode;
    }

    // Métodos de la interfaz ISubject
    @Override
    public void attach(IObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        // Notificamos a todos los que estén suscritos
        for (IObserver obs : observers) {
            obs.onMoraleUpdated(currentMorale);
        }
    }

    // Acciones que alteran el juego
    public void addMorale(int amount) {
        currentMorale += amount;
        System.out.println("Moral actual del colegio: " + currentMorale);
        notifyObservers();
    }

    public void deductMorale(int amount) {
        currentMorale -= amount;
        System.out.println("Moral actual del colegio: " + currentMorale);
        notifyObservers();

        if (currentMorale <= 30 && !isInTowerDefenseMode) {
            switchToTowerDefenseMode();
        }
    }

    private void switchToTowerDefenseMode() {
        isInTowerDefenseMode = true;
        System.out.println("Moral demasiado baja: ¡Cambiando al estado de Defender!");
    }
}
