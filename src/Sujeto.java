
public interface Sujeto {
    void registrarObserver(Observer o);
    void removerObserver(Observer o);
    void notificarObservers();
}
