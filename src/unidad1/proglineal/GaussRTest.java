package unidad1.proglineal;

import java.text.DecimalFormat;

/*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Clase de testeo de la clase GaussR
*Programadores:
*Josué Trinidad Nigoa Nieto
*Ana Karen González Huijón
*Carmen Elizabeth García Romero
*Fecha:08/10/2025
*compile and run
 */
public class GaussRTest {

    public static void main(String[] args) {

        int R_pivote = 3;
        int C_pivote = 1;

        double[][] matrizEntrada = {
            {1.0, -60.0, -30.0, -20.0, 0.0, 0.0, 0.0, 0.0, 0.0},
            {0.0, 8.0, 6.0, 1.0, 1.0, 0.0, 0.0, 0.0, 48.0},
            {0.0, 4.0, 2.0, 1.5, 0.0, 1.0, 0.0, 0.0, 20.0},
            {0.0, 2.0, 1.5, 0.5, 0.0, 0.0, 1.0, 0.0, 8.0},
            {0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 5.0}
        };
        printMatrix(matrizEntrada);

        GaussR gauss = new GaussR(R_pivote, C_pivote, matrizEntrada);
        gauss.pivote();
        System.out.println();
        printMatrix(matrizEntrada);
        gauss.print();
    }

    public static void printMatrix(double[][] matrix) {
        DecimalFormat df = new DecimalFormat("0.0000");
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.print(String.format("%11s", df.format(value)));
            }
            System.out.println();
        }
    }
}
