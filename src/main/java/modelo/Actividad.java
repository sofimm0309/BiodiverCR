/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jimer
 */
public abstract class Actividad implements Calificable {

    private String enunciado;
    private String explicacion;
    private int puntajeMax;
    private int tiempoLimite;
    private int puntaje;
    private boolean respondida;

    public Actividad(String enunciado, String explicacion,
            int puntajeMax, int tiempoLimite) {

        this.enunciado = enunciado;
        this.explicacion = explicacion;
        this.puntajeMax = puntajeMax;
        this.tiempoLimite = tiempoLimite;
        this.puntaje = 0;
        this.respondida = false;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getExplicacion() {
        return explicacion;
    }

    @Override
    public int getPuntajeMax() {
        return puntajeMax;
    }

    public int getTiempoLimite() {
        return tiempoLimite;
    }

    @Override
    public int getPuntaje() {
        return puntaje;
    }

    public boolean isRespondida() {
        return respondida;
    }

    public void registrarRespuesta(int puntajeObtenido) {
        if (respondida == false) {
            puntaje = puntajeObtenido;
            respondida = true;
        }
    }

    public boolean esCorrecta() {
        if (respondida == true && puntaje == puntajeMax) {
            return true;
        } else {
            return false;
        }
    }

    public void reiniciar() {
        puntaje = 0;
        respondida = false;
    }

    public abstract int evaluar(String respuesta);

    public abstract String getTipo();

    public abstract String retroalimentar();
}
