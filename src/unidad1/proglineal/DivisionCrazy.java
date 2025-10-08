 
package unidad1.proglineal;
 /*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Prueba del coeciente y reglon pivote
*Programador: Josué Trinidad Nigoa Nieto
*Fecha:05/10/2025
*compile and run
*javac arreglos02_ContainsDuplicate.java
*java Arreglos02_ContainsDuplicate.java
 */
 
public class DivisionCrazy {
    private  double [] columna1;
    private  double [] columna2;
    private  double [] div;

    public DivisionCrazy(double[] columna1, double[] columna2, double[] div) {
        this.columna1 = columna1;
        this.columna2 = columna2;
        this.div = div;
    }
    public int resolver(){
         for (int i = 0; i <columna1.length; i++) {
            if(columna2[i]>0) {
                div[i]=columna1[i]/columna2[i];
            }
         else {
                //Se le asigna el valor maximo para que represente el infinito ya que es una division entre 0
                div[i] = Double.MAX_VALUE;
            }
        }

         
             int indiceMinimo = -1;
        double cocienteMinimo = Double.MAX_VALUE;
        for (int i = 0; i < div.length; i++) {
            if (div[i] < cocienteMinimo) {
                cocienteMinimo = div[i];
                indiceMinimo = i;
            }
        }
        
        if (cocienteMinimo == Double.MAX_VALUE) {
            return -1;
        }

        return indiceMinimo; 
    }

    }
