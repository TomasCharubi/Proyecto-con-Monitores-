package proyectomonitoralmacen;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tomas
 */
public class Etapa_p1 implements Runnable {

    Monitor etapa;

    public Etapa_p1(Monitor m) {
        this.etapa = m;
    }

    @Override
    public void run() {
        for (int i = 0; i < 12; i++) {
            try {
                etapa.producirElemento();
            } catch (InterruptedException ex) {
                Logger.getLogger(Etapa_p1.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
