/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sofia
 */
public class ResultadoIntento {

    private int numero;
    private int aciertos;
    private int errores;
    private int totalPreguntas;
    private int puntaje;
    private int puntajeMax;
    private int segundos;
    private boolean tiempoAgotado;

    public ResultadoIntento(int numero, Capitulo capitulo, int segundos, boolean tiempoAgotado) {
        
        Calificable calificacion = capitulo;
        this.numero = numero;
        this.aciertos = capitulo.getAciertos();
        this.errores = capitulo.getErrores();
        this.totalPreguntas = capitulo.getCantidadPreguntas();
        this.puntaje = calificacion.getPuntaje();
        this.puntajeMax = calificacion.getPuntajeMax();
        this.segundos = segundos;
        this.tiempoAgotado = tiempoAgotado;
    }

    public int getNumero() {
        return numero;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getErrores() {
        return errores;
    }
    
    public int getRespondidas() {
        return aciertos + errores;
    }

    public int getTotalPreguntas() {
        return totalPreguntas;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getPuntajeMax() {
        return puntajeMax;
    }

    public double getPorcentaje() {
        return puntaje * 100.0 / puntajeMax;
    }

    public int getSegundos() {
        return segundos;
    }
    
    public boolean isTiempoAgotado() {
        return tiempoAgotado;
    }

}
