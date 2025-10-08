package unidad1.proglineal;

/*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Clase de testeo de la clase  numero optimo
*Programadores:
*Josué Trinidad Nigoa Nieto
*Ana Karen González Huijón
*Carmen Elizabeth García Romero
*Fecha:08/10/2025
*compile and run
 */
public class numeroOptTest {

    public static void main(String[] args) {
        System.out.println("Prueba 1:");
        double[] entrada1 = {1, -3, -6, 9, 0, 1, -2};
        numeroOpt test1 = new numeroOpt(entrada1);
        int salida1 = test1.Resolver();
        System.out.println(salida1);

        System.out.println("Prueba 2:");
        double[] entrada2 = {1, 2, 3, 4};
        numeroOpt test2 = new numeroOpt(entrada2);
        int salida2 = test2.Resolver();
        System.out.println(salida2);
    }
}
