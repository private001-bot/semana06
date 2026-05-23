import java.util.ArrayList;
import java.util.List;

public class MonitorTiempo implements Sujeto {
    private float temperatura;
    private List<Observer> observers;

    public MonitorTiempo() {
        observers = new ArrayList<>();
    }
    public void setTemperatura(float t) {
        this.temperatura = t;
        notificarObservers();
    }

    public float getTemperatura() {
        return temperatura;
    }

    @Override
    public void registrarObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removerObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notificarObservers() {
        for (Observer observer : observers) {
            observer.actualizar(temperatura);
        }
    }
}
