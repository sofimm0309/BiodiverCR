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

    @Override
    public int evaluar(String respuesta) {

        if (!isRespondida()) {
            for (int i = 0; i < opciones.length; i++) {
                if (opciones[i].equals(respuesta)) {
                    int puntos = 0;
                    if (i == indiceCorrecto) {
                        puntos = getPuntajeMax();
                    }
                    registrarRespuesta(puntos);
                    break;
                }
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
            mensaje = "¡Respuesta correcta!\n " + getExplicacion();
        } else {
            mensaje = "Respuesta incorrecta.\nLa respuesta correcta es "
                    + opciones[indiceCorrecto] + ".\n" + getExplicacion();
        }

        return mensaje;
    }
}
