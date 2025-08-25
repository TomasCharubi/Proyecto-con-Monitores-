package proyectomonitoralmacen;

/**
 *
 * @author tomas
 */
public class Principal {

    public static void main(String[] args) {
        Monitor monitor = new Monitor();
        Thread hilo_1 = new Thread(new Etapa_p1(monitor));
        Thread hilo_2 = new Thread(new Etapa_p2(monitor));
        hilo_1.start();
        hilo_2.start();

    }
}
