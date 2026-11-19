package arrays;

import java.util.Arrays;

/**
 * Algoritmo para ordenar una matriz en orden creciente
 *
 * @author jvega
 */
public class OrdenarMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] A = {10, 2, -5, 5, 0, 1, 2};
        int[] B = {100, 20, -50, 15, 0};
        ordenar(A);
        System.out.println("Array ordenado por mi: " + Arrays.toString(A));
        ordenar(B);
        System.out.println("Array ordenado por mi: " + Arrays.toString(B));
        ordenarAlReves(B);
        System.out.println("Array ordenado al revés por mi: " + Arrays.toString(B));
    }

    static void ordenar(int[] matriz) { // La función no devuelve nada porque al cambiar la matriz de la función
        //estoy cambiando la matriz del programa principal porque tienen la misma referencia
        int aux;
        for (int i = 0; i < matriz.length; i++) {
            aux = matriz[i]; /* Valor auxiliar donde guardo el menor valor en cada 
               iteración de i supongo que el primer elemento es el menor valor y luego 
               lo iré cambiando a medida que encuentre valores menores.
               */
            for (int j = i + 1; j < matriz.length; j++) {
            /* Busco el menor valor de toda la matriz a partir del índice "j" y lo pongo en la primera 
               posición de esa iteración. En la siguiente iteración haré los mismo a partir del siguiente valor de i                    
            */
                if (aux > matriz[j]) {
                    aux = matriz[j]; // Guardo en aux en nuevo valor mínimo
                    //Alterno las posiciones, donde encuentra un mínimo ca,bia la posición con la del mínimo anterior
                    matriz[j] = matriz[i]; // Previamente he guardado  matriz[j] en aux para no perder su valor
                    matriz[i] = aux; //Meto en la primera posición de esa iteración el nuevo mínimo

                }
            }
        }
    }
    
   static void ordenarAlReves (int[] matriz) {
        int aux;
        for (int i = 0; i < matriz.length; i++) {
            aux = matriz[i];
            for (int j = i + 1; j < matriz.length; j++) {
                if (aux < matriz[j]) {
                    aux = matriz[j];
                    matriz[j] = matriz[i];
                    matriz[i] = aux;

                }
            }
        }
    } 
    
}
