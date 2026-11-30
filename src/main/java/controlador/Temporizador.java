/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionListener;
import javax.swing.Timer;

/**
 *
 * @author sofia
 */
public class Temporizador {
    
    private Timer reloj;
    private int limite;
    private int segundosRestantes;
    
    public Temporizador (ActionListener listener) {
        reloj = new Timer(1000, e -> {
            segundosRestantes--;
            listener.actionPerformed(e);
        });
    }
    
    public void iniciar(int segundos) {
        detener();
        limite = segundos;
        segundosRestantes = segundos;
        reloj.start();
    }
    
    public void detener() {
        reloj.stop();
    }
    
    public int getSegundosRestantes() {
        return segundosRestantes;
    }
    
    public int getSegundosUsados() {
        return limite = segundosRestantes;
    }
    
}
