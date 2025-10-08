package unidad1.proglineal;

/*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:proceso de pivoteo
*Programadores:
*Josué Trinidad Nigoa Nieto
*Ana Karen González Huijón
*Carmen Elizabeth García Romero
*Fecha:08/10/2025
*compile and run
 */
public class GaussR {

    private int r;
    private int c;
    private double[][] pl;

    public GaussR(int r, int c, double[][] pl) {
        this.r = r;
        this.c = c;
        this.pl = pl;
    }

    public void pivote() {
        double pivote = pl[r][c];
        for (int j = 0; j < pl[r].length; j++) {
            pl[r][j] /= pivote;

        }
        int numFilas = pl.length;
        for (int i = 0; i < numFilas; i++) {
            if (i != r) {
                double factor = pl[i][c];
                for (int j = 0; j < pl[r].length; j++) {
                    pl[i][j] -= factor * pl[r][j];
                }
            }
        }

    }

    public void print() {
        for (double[] fila : pl) {
            // Para cada valor en esa fila
            for (double valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}
