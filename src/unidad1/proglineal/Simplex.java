package unidad1.proglineal;

import java.text.DecimalFormat;

/*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Proceso del simplex
*Programadores:
*Josué Trinidad Nigoa Nieto
*Ana Karen González Huijón
*Carmen Elizabeth García Romero
*Fecha:08/10/2025
*compile and run
 */
public class Simplex {

    private double[][] pl;

    public Simplex(double[][] tablaInicial) {
        this.pl = tablaInicial;
    }

    public void resolver() {
        while (true) {
            print();
            System.out.println();

            double[] funcionObjetivo = pl[0];
            numeroOpt opt = new numeroOpt(funcionObjetivo);
            int cPivote = opt.Resolver();

            if (cPivote == -1) {
                break;
            }

            int Restricciones = pl.length - 1;
            double[] Pivote = new double[Restricciones];
            double[] colSolucion = new double[Restricciones];

            for (int i = 0; i < Restricciones; i++) {
                Pivote[i] = pl[i + 1][cPivote];
                colSolucion[i] = pl[i + 1][pl[0].length - 1];
            }

            double[] div = new double[Restricciones];
            DivisionCrazy dc = new DivisionCrazy(colSolucion, Pivote, div);
            int filaPivoteRelativa = dc.resolver();

            if (filaPivoteRelativa == -1) {
                System.out.println("Ya no hay numeros negativos");
                return;
            }
            int filaPivote = filaPivoteRelativa + 1;
            GaussR gauss = new GaussR(filaPivote, cPivote, pl);
            gauss.pivote();
            System.out.println();
        }

        print();
    }

    public void print() {
        DecimalFormat df = new DecimalFormat("0.0000");
        for (double[] fila : pl) {
            for (double valor : fila) {
                System.out.print(String.format("%11s", df.format(valor)));
            }
            System.out.println();
        }
    }
}
