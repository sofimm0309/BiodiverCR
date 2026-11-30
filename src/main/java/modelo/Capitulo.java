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

public class Capitulo extends Contenido implements Calificable {

    private String titulo;
    private String objetivo;
    private String rutaImagen;
    private ArrayList<Actividad> actividades;

    public Capitulo(String titulo, String objetivo, String texto, String rutaImagen) {
        super(texto);
        this.titulo = titulo;
        this.objetivo = objetivo;
        this.rutaImagen = rutaImagen;
        actividades = new ArrayList<Actividad>();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public Actividad getActividad(int indice) {
        return actividades.get(indice);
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

    public int getCantidadPreguntas() {
        return actividades.size();
    }

    public int getEtapa(int indicePregunta) {

        int etapa = 0;

        for (int i = 1; i <= indicePregunta; i++) {
            if (!actividades.get(i).getTipo().equals(actividades.get(i - 1).getTipo())) {
                etapa++;
            }
        }

        return etapa;
    }

    public boolean esUltimaDeEtapa(int indice) {

        return indice == actividades.size() - 1
                || !actividades.get(indice).getTipo().equals(actividades.get(indice + 1).getTipo());
    }

    public void reiniciar() {

        for (int i = 0; i < actividades.size(); i++) {
            actividades.get(i).reiniciar();
        }
    }
}
