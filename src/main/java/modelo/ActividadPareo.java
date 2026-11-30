/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jimer
 */
public class ActividadPareo extends Actividad {

    private String[] izquierda;
    private String[] derecha;
    private int[] paresCorrectos;

    public ActividadPareo(String enunciado, String explicacion,
            int puntajeMax, int tiempoLimite, String[] izquierda,
            String[] derecha, int[] paresCorrectos) {

        super(enunciado, explicacion, puntajeMax, tiempoLimite);
        this.izquierda = izquierda;
        this.derecha = derecha;
        this.paresCorrectos = paresCorrectos;
    }

    public String[] getIzquierda() {
        return izquierda;
    }

    public String[] getDerecha() {
        return derecha;
    }

    @Override
    public int evaluar(String respuesta) {

        int aciertos = 0;
        int puntajeObtenido = 0;

        if (!isRespondida() && respuesta != null) {

            String[] respuestas = respuesta.split(",", -1);

            if (respuestas.length != paresCorrectos.length) {
                return getPuntaje();
            }

            boolean[] usados = new boolean[derecha.length];

            try {

                for (int i = 0; i < paresCorrectos.length; i++) {

                    int indice = Integer.parseInt(respuestas[i]);

                    if (indice < 0 || indice >= derecha.length || usados[indice]) {
                        return getPuntaje();
                    }
                    usados[indice] = true;

                    if (indice == paresCorrectos[i]) {
                        aciertos++;
                    }
                }
            } catch (NumberFormatException e) {
                return getPuntaje();
            }

            puntajeObtenido = (aciertos * getPuntajeMax())
                    / paresCorrectos.length;

            registrarRespuesta(puntajeObtenido);
        }

        return getPuntaje();

    }

    @Override
    public String getTipo() {
        return "Pareo";
    }

    @Override
    public String retroalimentar() {

        String mensaje = "";

        if (isRespondida() == false) {
            mensaje = "Debes completar la actividad.";
        } else if (esCorrecta() == true) {
            mensaje = "¡Todos los pares son correctos!";
        } else if (getPuntaje() > 0) {
            mensaje = "Algunos pares son correctos.";
        } else {
            mensaje = "Los pares son incorrectos.";
        }

        if (isRespondida() == true) {
            mensaje = mensaje + "\n" + getExplicacion();
        }

        return mensaje;
    }
}
