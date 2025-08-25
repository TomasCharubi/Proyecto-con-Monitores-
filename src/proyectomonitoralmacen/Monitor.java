package proyectomonitoralmacen;

import java.util.Scanner;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author tomas
 */
public class Monitor {
    
    private Lock llave;
    private Condition A, B;
    private Scanner in = new Scanner(System.in);
    public int elem, i;
    private int V[] = new int[10];
    
    public Monitor() {
        llave = new ReentrantLock();
        A = llave.newCondition();
        B = llave.newCondition();
        elem = 0;
        i = 0;
    }
    
    public void setElem(int elem) {
        this.elem = elem;
    }
    
    public void producirElemento() throws InterruptedException {
        llave.lock();
        try {
            if (i == 10) {
                A.await();
            }
            V[i] = ingresarElemento();
            System.out.println("INGRESANDO PRODUCTO...");
            Thread.sleep(3000);
            i += 1;
            B.signal();
        } finally {
            llave.unlock();
        }
    }
    
    public void consumirElemento() throws InterruptedException {
        llave.lock();
        try {
            if (i == 0) {
                B.await();
            }
            elem = V[i-1];
            i -= 1;
            setElem(elem);
            System.out.println("SACANDO PRODUCTO...");
            Thread.sleep(3000);
            A.signal();
        } finally {
            llave.unlock();
        }
    }
    
    private int ingresarElemento() {
        System.out.println("INGRESE UN ELEMENTO:");
        elem = in.nextInt();
        in.nextLine();
        return elem;
    }
    
}
