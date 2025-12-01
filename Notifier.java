/**Observer Pattern + Singleton Pattern*/

import java.util.ArrayList;
import java.util.List;

public class Notifier {

    private static Notifier instance; // Singleton instance
    private List<Observer> observers;

    private Notifier() {              // private constructor
        observers = new ArrayList<>();
    }

    public static Notifier getInstance() {
        if (instance == null) {
            instance = new Notifier();
        }
        return instance;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void notifyAllObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}