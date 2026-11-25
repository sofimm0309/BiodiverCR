/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jimer
 */
public class Temporizador implements Runnable {

    private volatile int segundos;
    private volatile boolean activo;
    private Thread hilo;

    public Temporizador(int segundos) {
        this.segundos = segundos;
        this.activo = false;
    }

    public int getSegundos() {
        return segundos;
    }

    public void iniciar() {

        if (activo == false && segundos > 0) {
            activo = true;
            hilo = new Thread(this);
            hilo.start();
        }
    }

    @Override
    public void run() {

        while (activo == true && segundos > 0
                && Thread.currentThread() == hilo) {

            try {
                Thread.sleep(1000);

                if (activo == true
                        && Thread.currentThread() == hilo) {
                    segundos = segundos - 1;
                }

            } catch (InterruptedException e) {
                return;
            }
        }

        if (Thread.currentThread() == hilo) {
            activo = false;
        }
    }

    public void detener() {
        activo = false;

        if (hilo != null) {
            hilo.interrupt();
        }
    }

    public void reiniciar(int segundos) {
        detener();
        this.segundos = segundos;
    }

    public boolean tiempoAgotado() {

        if (segundos <= 0) {
            return true;
        } else {
            return false;
        }
    }
}
