/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad1.proglineal;

/**
 *
 * @author josue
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
        System.out.println( salida2);
}
}