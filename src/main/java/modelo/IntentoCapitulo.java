/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author amand
 */
public class IntentoCapitulo {
     private Capitulo capitulo;
    private int preguntaActual;
    private int ultimaPreguntaVisitada;
    private int etapasCompletadas;
    private int[] tiempos = new int[3];
    private int[] pares = {-1, -1, -1};
    private int seleccionIzquierda = -1;

    public IntentoCapitulo(Capitulo capitulo) {
        this.capitulo = capitulo;
        capitulo.reiniciar();
    }

    public Capitulo getCapitulo() {
        return capitulo;
    }

    public Actividad getPregunta() {
        return capitulo.getActividad(preguntaActual);
    }

    public int getPreguntaActual() {
        return preguntaActual;
    }

    public int getEtapa() {
        return capitulo.getEtapa(preguntaActual);
    }

    public int getEtapaActiva() {
        return capitulo.getEtapa(ultimaPreguntaVisitada);
    }

    public boolean estaCompletaLaEtapa() {
        return capitulo.esUltimaDeEtapa(preguntaActual) && getPregunta().isRespondida();
    }

    public boolean esUltimaPregunta() {
        return preguntaActual == capitulo.getCantidadPreguntas() - 1;
    }

    public int getEtapasCompletadas() {
        return etapasCompletadas;
    }

    public void avanzar() {

        if (!getPregunta().isRespondida()) {
            return;
        }

        if (etapasCompletadas == getEtapa() && estaCompletaLaEtapa()) {
            etapasCompletadas++;
        }

        if (!esUltimaPregunta()) {
            preguntaActual++;
            if (preguntaActual > ultimaPreguntaVisitada) {
                ultimaPreguntaVisitada = preguntaActual;
            }
        }
    }

    public void retroceder() {

        if (preguntaActual > 0) {
            preguntaActual--;
        }
    }

    public void guardarTiempo(int segundos) {
        tiempos[getEtapaActiva()] = segundos;
    }

    public int getTiempoTotal() {

        int total = 0;
        for (int i = 0; i < tiempos.length; i++) {
            total += tiempos[i];
        }
        return total;
    }

    public void seleccionarIzquierda(int indice) {
        seleccionIzquierda = indice;
    }

    public int getSeleccionIzquierda() {
        return seleccionIzquierda;
    }

    public int[] getPares() {
        return pares;
    }

    public void unirPar(int derecha) {

        for (int i = 0; i < pares.length; i++) {
            if (pares[i] == derecha) {
                pares[i] = -1;
            }
        }

        pares[seleccionIzquierda] = derecha;
        seleccionIzquierda = -1;

        String respuesta = "";
        for (int i = 0; i < pares.length; i++) {
            if (pares[i] == -1) {
                return;
            }
            if (i > 0) {
                respuesta += ",";
            }
            respuesta += pares[i];
        }
        getPregunta().evaluar(respuesta);
    }
}
