public class PantallaDeRelojInteligente implements Observer {
    @Override
    public void actualizar(float temperatura) {
        System.out.println("La temperatura en la Pantalla de Reloj Inteligente es : " + temperatura);
    }
}
