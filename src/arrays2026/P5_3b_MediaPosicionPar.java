
package arrays2026;

import java.util.Scanner;

/**
 *
 * @author Administrador
 */
public class P5_3b_MediaPosicionPar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce la dimensión del array: ");
        int n = teclado.nextInt();
        // Creo una reserva en memoria para un array de n enteros
        int[] enteros = new int[n];
        // Recorro el array y lo voy rellenando con valores que leo por teclado
        for (int i = 0; i < enteros.length; i++) {
            System.out.print("Introduce el elemento en la posicion " + i + " del array: ");
            enteros[i] = teclado.nextInt();
        }
        mostrar(enteros);
        
        System.out.println("Suma valores pares: " + sumaPar(enteros) );

    }
    
    
    

    static void mostrar(int[] matriz) {
        System.out.print("[");
        for (int i = 0; i < matriz.length; i++) {
            if (i < matriz.length - 1) {
                System.out.print(matriz[i] + ",");
            } else {
                System.out.print(matriz[i] + "]\n");
            }

        }
    }

    static int sumaPar(int[] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            if (i % 2 == 0) { // Solo suma cuando el índice es para
                suma += matriz[i]; // suma acumulativa
            }
        }      
        return suma;
    }
}
