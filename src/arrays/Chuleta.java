/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays;

/**
 *
 * @author jvega
 */
public class Chuleta {
    
     public static int[] añadir(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < matriz.length; i++) {
            aux[i] = matriz[i];
        }
        aux[aux.length-1]= n;
        return aux;
    }
    
}
