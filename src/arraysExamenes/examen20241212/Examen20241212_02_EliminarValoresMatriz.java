
package arraysExamenes.examen20241212;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


/**
 *
 * @author jvega
 */
public class Examen20241212_02_EliminarValoresMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[] matriz = new int[20];
        for (int i = 0 ; i < matriz.length; i++) {
            matriz[i] = random.nextInt(11);
        }
        System.out.println("Matriz:\n   " + Arrays.toString(matriz));
        System.out.print("Qué valor quieres eliminar de la matriz: ");
        int n = scanner.nextInt();
        
        int[] resultado = eliminaValor(matriz, n);
        System.out.println("Nueva matriz sin valores iguales a " + n + ":\n   " + Arrays.toString(resultado));
        
        
    }

    static int [] eliminaValor(int matriz[], int n) {
        int[] aux = new int[0];
        int contador = 0;
        for (int i = 0; i < matriz.length; i++) {
              if (matriz[i] != n) {
                  aux = añadir(aux, matriz[i]);
              } else {
                  contador ++;
              }    
              
        }
        if (contador == 0)
                  System.out.println("El valor que has elegigo no se encuentra en la matriz.");
              else
                  System.out.println("El valor que has elegigo se repetía " + contador + " veces en la matriz.");
        return aux;
    }
    
    static int[] añadir(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < matriz.length; i++) {
            aux[i] = matriz[i];
        }
        aux[aux.length-1]= n;
        return aux;
    }
    
}
