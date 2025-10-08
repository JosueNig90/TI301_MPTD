
package unidad1.proglineal;
/*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Clase de testeo de la clase simplex
*Programadores:
*Josué Trinidad Nigoa Nieto
*Ana Karen González Huijón
*Carmen Elizabeth García Romero
*Fecha:08/10/2025
*compile and run
 */
public class SimplexTest {
     public static void main(String[] args) {
        double[][] tablaInicial = 
           {{ 1.0, -60.0, -30.0, -20.0, 0.0, 0.0, 0.0, 0.0, 0.0  },
                  { 0.0, 8.0, 6.0, 1.0, 1.0, 0.0, 0.0, 0.0, 48.0 },
                  { 0.0, 4.0, 2.0, 1.5, 0.0, 1.0, 0.0, 0.0, 20.0 },
                  { 0.0, 2.0, 1.5, 0.5, 0.0, 0.0, 1.0, 0.0, 8.0  },
                  { 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 5.0  }};
        Simplex simplex = new Simplex(tablaInicial);
        simplex.resolver();
    }
}
