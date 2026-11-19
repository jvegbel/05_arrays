/*
 Haz un programa que construya una matriz con 20 valores aleatorios entre 0 y 10.
   a) Muestra los valores de la matriz creada.
   b) Elimina de la matriz todos los valores  iguales a un número n entre 0 y 20 
      que es leido por teclado. La matriz irá disminuyendo su longitud a medida 
      que vaya encontrando los valores.
   c) El programa debe decir cuantas veces se repetía el nº eliminado
   d) Debe mostrar la nueva matriz con los valores eliminados.

*/
package arrays;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author jvega
 */
public class EliminarValorMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Random random = new Random();
         Scanner scanner = new Scanner(System.in);
         int [] matriz = new int[20];
         for (int i =0; i < matriz.length; i++)
             matriz[i]= random.nextInt(21);
         System.out.println(Arrays.toString(matriz));
         System.out.println("¿Qué número quieres buscar y eliminar de la matriz?: ");
         int n = scanner.nextInt();
         
         matriz = eliminaValor(matriz,n);      
         System.out.println(Arrays.toString(matriz));
         System.out.printf("Se han eliminado %d elementos\n", 20-matriz.length);
    }
    
    static int [] eliminaValor(int [] matriz, int n){
        int [] aux = new int[0];
         for (int i =0; i < matriz.length; i++) {
             if (matriz[i] != n) 
                 aux=Chuleta.añadir(aux, matriz[i]);
         }            
        return aux;
    }
    
}
