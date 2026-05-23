public class TiempoApp {
    public static void main(String[] args) {
        MonitorTiempo monitor = new MonitorTiempo();

        PantallaLCD lcd = new PantallaLCD();
        VentanaDeComputador ventana = new VentanaDeComputador();
        PantallaDeRelojInteligente reloj = new PantallaDeRelojInteligente();

        monitor.registrarObserver(lcd);
        monitor.registrarObserver(ventana);
        monitor.registrarObserver(reloj);

        monitor.setTemperatura(20.0f);
    }
}