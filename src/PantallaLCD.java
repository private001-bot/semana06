public class PantallaLCD implements Observer{
    public void actualizar(float temperatura) {
        System.out.println("La Temperatura en la Pantalla LCD es : " + temperatura);
    }
}
