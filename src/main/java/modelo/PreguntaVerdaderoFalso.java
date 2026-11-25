/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class PreguntaVerdaderoFalso extends Actividad {

    private boolean correcta;

    public PreguntaVerdaderoFalso(String enunciado, String explicacion,
            int puntajeMax, int tiempoLimite, boolean correcta) {

        super(enunciado, explicacion, puntajeMax, tiempoLimite);
        this.correcta = correcta;
    }

    public boolean isCorrecta() {
        return correcta;
    }

    @Override
    public int evaluar(String respuesta) {

        boolean respuestaUsuario;

        if (respuesta.equals("Verdadero")) {
            respuestaUsuario = true;
        } else if (respuesta.equals("Falso")) {
            respuestaUsuario = false;
        } else {
            return getPuntaje();
        }

        if (isRespondida() == false) {

            if (respuestaUsuario == correcta) {
                registrarRespuesta(getPuntajeMax());
            } else {
                registrarRespuesta(0);
            }
        }

        return getPuntaje();
    }

    @Override
    public String getTipo() {
        return "Verdadero/Falso";
    }

    @Override
    public String retroalimentar() {

        String mensaje = "";

        if (isRespondida() == false) {
            mensaje = "Debes responder la pregunta.";
        } else if (esCorrecta() == true) {
            mensaje = "¡Respuesta correcta! " + getExplicacion();
        } else {
            mensaje = "Respuesta incorrecta. " + getExplicacion();
        }

        return mensaje;
    }
}
