package proyectomonitoralmacen;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tomas
 */
public class Etapa_p2 implements Runnable {

    Monitor etapa;

    public Etapa_p2(Monitor etapa) {
        this.etapa = etapa;
    }

    @Override
    public void run() {
        for (int i = 0; i < 12; i++) {
            try {
                etapa.consumirElemento();
                System.out.println(etapa.elem);
            } catch (InterruptedException ex) {
                Logger.getLogger(Etapa_p2.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
