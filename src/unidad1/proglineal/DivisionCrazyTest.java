/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad1.proglineal;
import java.util.Arrays;

/**
 *
 * @author josue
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
