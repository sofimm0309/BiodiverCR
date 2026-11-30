/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author sofia
 */
public class Libro {

    private ArrayList<Capitulo> capitulos = new ArrayList<>();
    private ResultadoIntento[][] historial;
    private int maxIntentos = 3;

    public Libro() {
        BancoCapitulos banco = new BancoCapitulos();
        capitulos.add(banco.crearBosques());
        capitulos.add(banco.crearManglares());
        capitulos.add(banco.crearCostas());
        capitulos.add(banco.crearIslas());
        reiniciarHistorial();
    }

    public Capitulo getCapitulo(int indice) {
        return capitulos.get(indice);
    }

    public int getCantidadCapitulos() {
        return capitulos.size();
    }

    public int getMaxIntentos() {
        return maxIntentos;
    }

    public int getCantidadIntentos(int capitulo) {
        int cantidad = 0;
        for (int i = 0; i < maxIntentos; i++) {
            if (historial[capitulo][i] != null) {
                cantidad++;
            }
        }
        return cantidad;

    }

    public ResultadoIntento guardarIntento(int capitulo, IntentoCapitulo intento, boolean tiempoAgotado) {

        int indice = getCantidadIntentos(capitulo);
        if (indice >= maxIntentos) {
            return null;
        }
        ResultadoIntento resultado = new ResultadoIntento(indice + 1, intento.getCapitulo(),
                intento.getTiempoTotal(), tiempoAgotado);
        historial[capitulo][indice] = resultado;
        return resultado;

    }

    public ResultadoIntento getResultado(int capitulo, int intento) {
        return historial[capitulo][intento];
    }

    public double getPromedio(int capitulo) {
        double total = 0;
        int cantidad = getCantidadIntentos(capitulo);

        for (int i = 0; i < cantidad; i++) {
            total += historial[capitulo][i].getPorcentaje();
        }

        if (cantidad == 0) {
            return 0;
        }
        return total / cantidad;
    }

    public double getPromedioGeneral() {
        double total = 0;
        int cantidad = 0;

        for (int i = 0; i < capitulos.size(); i++) {
            int intentos = getCantidadIntentos(i);
            total += getPromedio(i) * intentos;
            cantidad += intentos;
        }
        if (cantidad == 0) {
            return 0;
        }
        return total / cantidad;
    }

    public void reiniciarHistorial() {
        historial = new ResultadoIntento[capitulos.size()][maxIntentos];
        for (int i = 0; i < capitulos.size(); i++) {
            capitulos.get(i).reiniciar();
        }
    }

}
