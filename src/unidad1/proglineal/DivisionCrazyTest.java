package unidad1.proglineal;

import java.util.Arrays;

/*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Clase de testeo de divisionCrazy
*Programadores:
*Josué Trinidad Nigoa Nieto
*Ana Karen González Huijón
*Carmen Elizabeth García Romero
*Fecha:08/10/2025
*compile and run
 */
public class DivisionCrazyTest {

    public static void main(String[] args) {
        double[] columna = {48.0, 20.0, 8.0, 5.0};
        double[] pivote = {8.0, 4.0, 2.0, 0.0};
        double[] div = new double[columna.length];

        System.out.println("Columna: " + Arrays.toString(columna));
        System.out.println("Pivote:   " + Arrays.toString(pivote));

        DivisionCrazy dc = new DivisionCrazy(columna, pivote, div);

        int fila = dc.resolver();
        System.out.println("Cocientes calculados: " + Arrays.toString(div));
        System.out.println("Salida obtenida: " + fila);

    }
}
