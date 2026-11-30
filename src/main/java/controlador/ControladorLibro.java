/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import modelo.Actividad;
import modelo.ActividadPareo;
import modelo.Capitulo;
import modelo.IntentoCapitulo;
import modelo.Libro;
import modelo.PreguntaSeleccionUnica;
import modelo.PreguntaVerdaderoFalso;
import modelo.ResultadoIntento;
import vista.VentanaConfirmarMenu;
import vista.VentanaLectura;
import vista.VentanaPareo;
import vista.VentanaPrincipal;
import vista.VentanaResultados;
import vista.VentanaSeleccionUnica;
import vista.VentanaVerdaderoFalso;

/**
 *
 * @author sofia
 */
public class ControladorLibro implements ActionListener {

    private Libro libro;
    private VentanaPrincipal menu;
    private JFrame ventana;
    private Temporizador temporizador;
    private IntentoCapitulo intento;
    private int capituloActual;
    private boolean resultadosGenerales;
    private boolean confirmandoSalida;
    private VentanaConfirmarMenu confirmacionMenu;

    public ControladorLibro() {
        libro = new Libro();
        temporizador = new Temporizador(e -> actualizarReloj());
        menu = new VentanaPrincipal();
        menu.ventanaPrincipalListener(this);
        confirmacionMenu = new VentanaConfirmarMenu();
        confirmacionMenu.ventanaConfirmarMenuListener(this);
        menu.mostrarDescripcion("Explora la biodiversidad del Pacifico costarricense.\n"
                + "Lee y juega para descubrir sus bosques, manglares, \n"
                + "playas e islas.");
        menu.mostrarCapitulos(libro.getCapitulo(0).getTitulo(), libro.getCapitulo(1).getTitulo(),
                libro.getCapitulo(2).getTitulo(), libro.getCapitulo(3).getTitulo());
    }

    public void inicio() {
        mostrar(menu);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String opcion = e.getActionCommand();

        if (confirmandoSalida) {
            switch (opcion) {
                case "CONFIRMAR_MENU":
                    mostrarConfirmacion(false);
                    descartarIntento();
                    break;

                case "CANCELAR_MENU":
                    mostrarConfirmacion(false);
                    break;
            }
            return;
        }

        switch (opcion) {
            case "CAPITULO_0":
                abrirCapitulo(0);
                break;
            case "CAPITULO_1":
                abrirCapitulo(1);
                break;
            case "CAPITULO_2":
                abrirCapitulo(2);
                break;
            case "CAPITULO_3":
                abrirCapitulo(3);
                break;
            case "EMPEZAR":
                intento = new IntentoCapitulo(libro.getCapitulo(capituloActual));
                temporizador.iniciar(intento.getPregunta().getTiempoLimite());
                mostrarPregunta();
                break;
            case "MENU":
                volverAlMenu();
                break;
            case "SALIR":
                System.exit(0);
                break;
            case "OPCION_0":
                responderOpcion(0);
                break;
            case "OPCION_1":
                responderOpcion(1);
                break;
            case "OPCION_2":
                responderOpcion(2);
                break;
            case "OPCION_3":
                responderOpcion(3);
                break;
            case "VERDADERO":
                responderVerdaderoFalso("Verdadero");
                break;
            case "FALSO":
                responderVerdaderoFalso("Falso");
                break;
            case "IZQUIERDA_0":
                seleccionarIzquierda(0);
                break;
            case "IZQUIERDA_1":
                seleccionarIzquierda(1);
                break;
            case "IZQUIERDA_2":
                seleccionarIzquierda(2);
                break;
            case "DERECHA_0":
                unirPar(0);
                break;
            case "DERECHA_1":
                unirPar(1);
                break;
            case "DERECHA_2":
                unirPar(2);
                break;
            case "ATRAS":
                if (intento != null) {
                    intento.retroceder();
                    mostrarPregunta();
                }
                break;
            case "SIGUIENTE":
                avanzar();
                break;
            case "RESULTADOS":
                mostrarResultadosGenerales();
                break;
            case "REINTENTAR":
                if (resultadosGenerales) {
                    VentanaResultados resultados = (VentanaResultados) ventana;
                    resultados.mostrarResultados(
                            "Al intentar de nuevo, borrarás todos los registros\n"
                            + "de las actividades. ¿Estás seguro?");
                    resultados.mostrarBotonesConfirmacionReinicio();
                } else {
                    abrirCapitulo(capituloActual);
                }
                break;

            case "CONFIRMAR_REINICIO":
                libro.reiniciarHistorial();
                volverAlMenu();
                break;

            case "CANCELAR_REINICIO":
                mostrarResultadosGenerales();
                break;
        }

    }

    private void abrirCapitulo(int indice) {
        if (libro.getCantidadIntentos(indice) >= libro.getMaxIntentos()) {
            JOptionPane.showMessageDialog(ventana, "Ya alcanzaste el máximo de 3 intentos para este capítulo.");
            return;
        }

        capituloActual = indice;
        Capitulo capitulo = libro.getCapitulo(indice);
        VentanaLectura lectura = new VentanaLectura();
        lectura.ventanaLecturaListener(this);
        lectura.mostrarTitulo(capitulo.getTitulo());
        lectura.mostrarObjetivo(capitulo.getObjetivo());
        lectura.mostrarContenido(capitulo.getTexto());
        lectura.mostrarImagen(capitulo.getRutaImagen());
        mostrar(lectura);
    }

    private void mostrar(JFrame nueva) {

        if (ventana != null && ventana != nueva) {
            ventana.dispose();
        }
        ventana = nueva;

        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
    }

    private void mostrarPregunta() {

        Actividad pregunta = intento.getPregunta();
        switch (pregunta.getTipo()) {
            case "Selección única":
                abrirSeleccionUnica((PreguntaSeleccionUnica) pregunta);
                break;
            case "Verdadero/Falso":
                abrirVerdaderoFalso((PreguntaVerdaderoFalso) pregunta);
                break;
            case "Pareo":
                abrirPareo((ActividadPareo) pregunta);
                break;
        }
        mostrarTiempo();
    }

    private void abrirSeleccionUnica(PreguntaSeleccionUnica pregunta) {
        VentanaSeleccionUnica seleccion = new VentanaSeleccionUnica();
        seleccion.ventanaSeleccionUnicaListener(this);
        int numero = intento.getPreguntaActual() + 1;
        seleccion.mostrarActividad(numero);
        seleccion.mostrarEnunciado(pregunta.getEnunciado());
        seleccion.mostrarOpciones(pregunta.getOpciones());
        seleccion.habilitarAtras(numero > 1);
        actualizarSeleccionUnica(seleccion, pregunta);
        mostrar(seleccion);
        seleccion.mostrarProgreso(intento.getEtapasCompletadas());
    }

    private void abrirVerdaderoFalso(PreguntaVerdaderoFalso pregunta) {
        VentanaVerdaderoFalso verdaderoFalso = new VentanaVerdaderoFalso();
        verdaderoFalso.ventanaVerdaderoFalsoListener(this);
        verdaderoFalso.mostrarEnunciado(pregunta.getEnunciado());
        actualizarVerdaderoFalso(verdaderoFalso, pregunta);
        mostrar(verdaderoFalso);
        verdaderoFalso.mostrarProgreso(intento.getEtapasCompletadas());
    }

    private void abrirPareo(ActividadPareo pregunta) {
        VentanaPareo pareo = new VentanaPareo();
        pareo.ventanaPareoListener(this);
        pareo.mostrarEnunciado(pregunta.getEnunciado());
        pareo.mostrarColumnaDerecha(pregunta.getDerecha());
        actualizarPareo(pareo, pregunta);
        mostrar(pareo);
        pareo.mostrarProgreso(intento.getEtapasCompletadas());
    }

    private void responderOpcion(int indice) {

        if (intento == null || !"Selección única".equals(intento.getPregunta().getTipo())) {
            return;
        }

        PreguntaSeleccionUnica pregunta = (PreguntaSeleccionUnica) intento.getPregunta();
        String[] opciones = pregunta.getOpciones();
        responder(opciones[indice]);
    }

    private void responderVerdaderoFalso(String respuesta) {

        if (intento != null && "Verdadero/Falso".equals(intento.getPregunta().getTipo())) {
            responder(respuesta);
        }
    }

    private void responder(String respuesta) {

        Actividad pregunta = intento.getPregunta();
        if (!pregunta.isRespondida()) {
            pregunta.evaluar(respuesta);
            actualizarRespuesta();
        }
    }

    private void seleccionarIzquierda(int indice) {

        if (intento != null && "Pareo".equals(intento.getPregunta().getTipo())
                && !intento.getPregunta().isRespondida()) {
            intento.seleccionarIzquierda(indice);
            actualizarRespuesta();
        }
    }

    private void unirPar(int indice) {

        if (intento != null && "Pareo".equals(intento.getPregunta().getTipo())
                && !intento.getPregunta().isRespondida() && intento.getSeleccionIzquierda() >= 0) {
            intento.unirPar(indice);
            actualizarRespuesta();
        }
    }

    private void actualizarRespuesta() {

        if (intento.estaCompletaLaEtapa()) {
            detenerReloj();
            mostrarTiempo();
        }

        Actividad pregunta = intento.getPregunta();
        switch (pregunta.getTipo()) {
            case "Selección única":
                actualizarSeleccionUnica((VentanaSeleccionUnica) ventana, (PreguntaSeleccionUnica) pregunta);
                break;
            case "Verdadero/Falso":
                actualizarVerdaderoFalso((VentanaVerdaderoFalso) ventana, (PreguntaVerdaderoFalso) pregunta);
                break;
            case "Pareo":
                actualizarPareo((VentanaPareo) ventana, (ActividadPareo) pregunta);
                break;
        }
    }

    private void actualizarSeleccionUnica(VentanaSeleccionUnica seleccion, PreguntaSeleccionUnica pregunta) {
        boolean respondida = pregunta.isRespondida();
        seleccion.habilitarOpciones(!respondida);
        seleccion.habilitarSiguiente(respondida);
        seleccion.mostrarPanelRetroalimentacion(respondida);

        if (respondida) {
            String[] lineas = pregunta.retroalimentar().split("\n", 2);
            seleccion.mostrarRetroalimentacion(lineas[0], lineas[1]);
            seleccion.mostrarPuntos(pregunta.getPuntaje(), pregunta.getPuntajeMax());
        }
    }

    private void actualizarVerdaderoFalso(VentanaVerdaderoFalso verdaderoFalso, PreguntaVerdaderoFalso pregunta) {
        boolean respondida = pregunta.isRespondida();
        verdaderoFalso.habilitarOpciones(!respondida);
        verdaderoFalso.habilitarSiguiente(respondida);
        verdaderoFalso.mostrarPanelRetroalimentacion(respondida);

        if (respondida) {
            String[] lineas = pregunta.retroalimentar().split("\n", 2);
            verdaderoFalso.mostrarRetroalimentacion(lineas[0], lineas[1]);
            verdaderoFalso.mostrarPuntos(pregunta.getPuntaje(), pregunta.getPuntajeMax());
        }
    }

    private void actualizarPareo(VentanaPareo pareo, ActividadPareo pregunta) {
        boolean respondida = pregunta.isRespondida();
        int seleccion = intento.getSeleccionIzquierda();
        int formados = 0;
        String[] elementos = pregunta.getIzquierda();
        int[] pares = intento.getPares();
        String[] izquierda = new String[elementos.length];

        for (int i = 0; i < izquierda.length; i++) {
            int par = pares[i];
            izquierda[i] = elementos[i];
            if (par >= 0) {
                formados++;
                izquierda[i] += " → " + (par + 1);
            }
        }

        pareo.mostrarColumnaIzquierda(izquierda);
        pareo.habilitarColumnaIzquierda(!respondida && seleccion != 0,
                !respondida && seleccion != 1, !respondida && seleccion != 2);
        pareo.habilitarColumnaDerecha(!respondida && seleccion >= 0);

        if (respondida) {
            pareo.mostrarIndicacion("Pares formados " + formados + " de " + izquierda.length);
        } else if (seleccion >= 0) {
            pareo.mostrarIndicacion("Elige la pareja de " + elementos[seleccion] + " en la derecha.");
        } else {
            pareo.mostrarIndicacion("Elige una opción de la izquierda. Pares formados "
                    + formados + " de " + izquierda.length);
        }

        pareo.habilitarSiguiente(respondida);
        pareo.mostrarPanelRetroalimentacion(respondida);
        if (respondida) {
            String[] lineas = pregunta.retroalimentar().split("\n", 2);
            pareo.mostrarRetroalimentacion(lineas[0], lineas[1]);
            pareo.mostrarPuntos(pregunta.getPuntaje(), pregunta.getPuntajeMax());
        }
    }

    private void avanzar() {

        if (intento == null || !intento.getPregunta().isRespondida()) {
            return;
        }

        boolean ultima = intento.esUltimaPregunta();
        int etapaActiva = intento.getEtapaActiva();
        intento.avanzar();

        if (ultima) {
            finalizarIntento(false);
        } else {
            if (intento.getEtapaActiva() != etapaActiva) {
                temporizador.iniciar(intento.getPregunta().getTiempoLimite());
            }
            mostrarPregunta();
        }
    }

    private void actualizarReloj() {

        if (intento != null) {
            mostrarTiempo();
            if (temporizador.getSegundosRestantes() == 0) {
                detenerReloj();
                finalizarIntento(true);
            }
        }
    }

    private void detenerReloj() {
        temporizador.detener();
        intento.guardarTiempo(temporizador.getSegundosUsados());
    }

    private void mostrarTiempo() {

        int restante = temporizador.getSegundosRestantes();
        int minutos = restante / 60;
        int segundos = restante - minutos * 60;
        String tiempo = "Tiempo " + String.format("%02d", minutos) + ":" + String.format("%02d", segundos);

        switch (intento.getPregunta().getTipo()) {
            case "Selección única":
                ((VentanaSeleccionUnica) ventana).mostrarTiempo(tiempo);
                break;
            case "Verdadero/Falso":
                ((VentanaVerdaderoFalso) ventana).mostrarTiempo(tiempo);
                break;
            case "Pareo":
                ((VentanaPareo) ventana).mostrarTiempo(tiempo);
                break;
        }
    }

    private void volverAlMenu() {

        if (intento == null) {
            mostrar(menu);
        } else {
            mostrarConfirmacion(true);
        }
    }

    private void mostrarConfirmacion(boolean mostrar) {

        confirmandoSalida = mostrar;

        if (mostrar) {
            confirmacionMenu.setLocationRelativeTo(ventana);
        }

        ventana.setEnabled(!mostrar);
        confirmacionMenu.setVisible(mostrar);
    }

    private void descartarIntento() {
        temporizador.detener();
        intento.getCapitulo().reiniciar();
        intento = null;
        confirmandoSalida = false;
        mostrar(menu);
    }

    private void finalizarIntento(boolean tiempoAgotado) {

        ResultadoIntento resultado = libro.guardarIntento(capituloActual, intento, tiempoAgotado);
        int etapas = intento.getEtapasCompletadas();
        String titulo = "Resultados · " + intento.getCapitulo().getTitulo();
        intento = null;
        resultadosGenerales = false;
        confirmandoSalida = false;

        if (tiempoAgotado) {
            if (confirmandoSalida) {
                mostrarConfirmacion(false);
            }
            JOptionPane.showMessageDialog(ventana, "Se ha acabado el tiempo, lo siento!");
        }

        VentanaResultados resultados = new VentanaResultados();
        resultados.ventanaResultadosListener(this);
        resultados.mostrarTitulo(titulo);
        resultados.mostrarResultados(describirIntento(resultado));
        mostrar(resultados);
        resultados.mostrarProgreso(etapas);
    }

    private void mostrarResultadosGenerales() {

        int totalPuntos = 0;
        int maximoPuntos = 0;
        int cantidadIntentos = 0;
        String detalle = "";

        for (int capitulo = 0; capitulo < libro.getCantidadCapitulos(); capitulo++) {
            detalle += "\n" + (capitulo + 1) + ". " + libro.getCapitulo(capitulo).getTitulo() + "\n";
            int cantidad = libro.getCantidadIntentos(capitulo);
            if (cantidad == 0) {
                detalle += "Sin intentos registrados.\n";
            } else {
                detalle += "Promedio del capítulo " + porcentaje(libro.getPromedio(capitulo)) + "\n";
                for (int i = 0; i < cantidad; i++) {
                    ResultadoIntento resultado = libro.getResultado(capitulo, i);
                    totalPuntos += resultado.getPuntaje();
                    maximoPuntos += resultado.getPuntajeMax();
                    cantidadIntentos++;
                    detalle += "\n" + describirIntento(resultado);
                }
            }
        }

        String resumen = "Aún no hay intentos registrados.\n";
        if (cantidadIntentos > 0) {
            resumen = "Intentos registrados " + cantidadIntentos + "\n"
                    + "Puntaje total " + totalPuntos + " de " + maximoPuntos + "\n"
                    + "Promedio general " + porcentaje(libro.getPromedioGeneral()) + "\n";
        }

        resultadosGenerales = true;
        VentanaResultados resultados = new VentanaResultados();
        resultados.ventanaResultadosListener(this);
        resultados.mostrarTitulo("Resultados generales");
        resultados.mostrarResultados(resumen + detalle);
        resultados.mostrarBarra(false);
        mostrar(resultados);
    }

    private String describirIntento(ResultadoIntento resultado) {

        int segundos = resultado.getSegundos();
        int minutos = segundos / 60;
        int segundosRestantes = segundos - minutos * 60;
        String tiempo = String.format("%02d", minutos) + ":" + String.format("%02d", segundosRestantes);
        String estado = "";
        if (resultado.isTiempoAgotado()) {
            estado = " · Tiempo agotado";
        }

        return "Intento " + resultado.getNumero() + estado
                + "\nPreguntas respondidas " + resultado.getRespondidas() + " de " + resultado.getTotalPreguntas()
                + "\nAciertos " + resultado.getAciertos() + "   |   Errores " + resultado.getErrores()
                + "\nPuntaje " + resultado.getPuntaje() + " de " + resultado.getPuntajeMax()
                + "   |   Desempeño " + porcentaje(resultado.getPorcentaje())
                + "\nTiempo empleado " + tiempo + "\n";
    }

    private String porcentaje(double valor) {
        return String.format("%.1f", valor) + "%";
    }

}
