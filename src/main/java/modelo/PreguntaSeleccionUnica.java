/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jimer
 */
public class PreguntaSeleccionUnica extends Actividad {

    private String[] opciones;
    private int indiceCorrecto;

    public PreguntaSeleccionUnica(String enunciado, String explicacion,
            int puntajeMax, int tiempoLimite, String[] opciones,
            int indiceCorrecto) {

        super(enunciado, explicacion, puntajeMax, tiempoLimite);
        this.opciones = opciones;
        this.indiceCorrecto = indiceCorrecto;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public int getIndiceCorrecto() {
        return indiceCorrecto;
    }

    @Override
    public int evaluar(String respuesta) {

        if (isRespondida() == false) {

            if (opciones[indiceCorrecto].equals(respuesta)) {
                registrarRespuesta(getPuntajeMax());
            } else {
                registrarRespuesta(0);
            }
        }

        return getPuntaje();
    }

    @Override
    public String getTipo() {
        return "Selección única";
    }

    @Override
    public String retroalimentar() {

        String mensaje = "";

        if (isRespondida() == false) {
            mensaje = "Debes responder la pregunta.";
        } else if (esCorrecta() == true) {
            mensaje = "¡Respuesta correcta! " + getExplicacion();
        } else {
            mensaje = "Respuesta incorrecta. La respuesta correcta es: "
                    + opciones[indiceCorrecto] + "\n" + getExplicacion();
        }

        return mensaje;
    }
}
