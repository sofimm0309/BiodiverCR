/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jimer
 */
import java.util.ArrayList;

public class Capitulo implements Calificable {

    private String titulo;
    private String texto;
    private String rutaImagen;
    private ArrayList<Actividad> actividades;

    public Capitulo(String titulo, String texto, String rutaImagen) {

        this.titulo = titulo;
        this.texto = texto;
        this.rutaImagen = rutaImagen;
        actividades = new ArrayList<Actividad>();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTexto() {
        return texto;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public ArrayList<Actividad> getActividades() {
        return actividades;
    }

    public void agregarActividad(Actividad actividad) {
        actividades.add(actividad);
    }

    @Override
    public int getPuntaje() {

        int total = 0;

        for (int i = 0; i < actividades.size(); i++) {
            total = total + actividades.get(i).getPuntaje();
        }

        return total;
    }

    @Override
    public int getPuntajeMax() {

        int total = 0;

        for (int i = 0; i < actividades.size(); i++) {
            total = total + actividades.get(i).getPuntajeMax();
        }

        return total;
    }

    public int getRespondidas() {

        int respondidas = 0;

        for (int i = 0; i < actividades.size(); i++) {

            if (actividades.get(i).isRespondida() == true) {
                respondidas = respondidas + 1;
            }
        }

        return respondidas;
    }

    public int getAciertos() {

        int aciertos = 0;

        for (int i = 0; i < actividades.size(); i++) {

            if (actividades.get(i).esCorrecta() == true) {
                aciertos = aciertos + 1;
            }
        }

        return aciertos;
    }

    public int getErrores() {

        int errores = 0;

        for (int i = 0; i < actividades.size(); i++) {

            if (actividades.get(i).isRespondida() == true
                    && actividades.get(i).esCorrecta() == false) {

                errores = errores + 1;
            }
        }

        return errores;
    }

    public int getProgreso() {

        int progreso = 0;

        if (actividades.size() > 0) {
            progreso = (getRespondidas() * 100)
                    / actividades.size();
        }

        return progreso;
    }

    public double getPorcentaje() {

        double porcentaje = 0;

        if (getPuntajeMax() > 0) {
            porcentaje = (getPuntaje() * 100.0)
                    / getPuntajeMax();
        }

        return porcentaje;
    }

    public void reiniciar() {

        for (int i = 0; i < actividades.size(); i++) {
            actividades.get(i).reiniciar();
        }
    }
}
