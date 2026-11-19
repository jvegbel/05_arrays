/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arrays;

/**
 *
 * @author jvega
 */
public class EjemploArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] matriz = {1,2,3,4,5,6,7};
        int[] prueba = {1,2,3,4,5,6,7,8};
        System.out.println("Referecia matriz original: " +matriz);
        System.out.println("Referecia prueba original: " + prueba);
        matriz = prueba;
        System.out.println("Referecia prueba modificada: " + prueba);
        System.out.println(matriz);
    }
    
}
