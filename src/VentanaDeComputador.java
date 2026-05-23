public class VentanaDeComputador implements Observer {
    @Override
    public void actualizar(float temperatura) {
        System.out.println("La Temperatura en la Ventana es : " + temperatura);
    }
}
