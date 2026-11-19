
package arraysExamenes.examen20241212;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author jvega
 */
public class Examen20241212_01_InsertarMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // Establecer el Locale a US para que lea y escriba decimales con puntos en vez de comas
        Scanner scanner = new Scanner(System.in);
        int matriz[]  = {1, 2, 3, 4, 5, 6, 7} ;
        double[] reales = {0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7};
        int opcion =0;

        System.out.println("Matriz enteros: " + Arrays.toString(matriz));
        System.out.println("Matriz reales: " + Arrays.toString(reales));
        

        while (opcion != 5) {
            menu();
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.print("¿Qué valor quieres añadir al principio de la matriz de enteros? ");
                    int n = scanner.nextInt();
                    matriz= insertar(matriz, n);
                    System.out.println ("La matriz con el valor añadido es: " + Arrays.toString(matriz));
                }
                case 2 -> {
                    System.out.println("¿Qué valor quieres añadir a la matriz? ");
                    int n = scanner.nextInt();
                    System.out.println("¿En que posición de la matriz quieres insertarlo? ");
                    int indice = scanner.nextInt();
                    matriz= insertar(matriz, n, indice);
                    System.out.println ("La matriz con el valor añadido es: " + Arrays.toString(matriz)); 
                }
                case 3 -> {
                    System.out.print("¿Qué valor quieres añadir al principio de la matriz de números reales? ");
                    double r = scanner.nextDouble();
                    reales= insertar(reales, r);
                    System.out.println ("La matriz con el valor añadido es: " + Arrays.toString(reales));
                    
                }
                case 4 -> {
                    System.out.print("Saliendo del programa");
                    return;
                }
                default -> {
                  System.out.print("Opción no válida");
                }
            }

        }
 
    }

    static int[] insertar(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        aux[0]= n;
        for (int i = 0; i < matriz.length; i++) {
            aux[i + 1] = matriz[i];
        }
        return aux;
    }

    // Función sobrecargada para matrices de número reales
     static double[] insertar(double[] matriz, double r) {
        double[] aux = new double[matriz.length + 1];
        aux[0]= r;
        for (int i = 0; i < matriz.length; i++) {
            aux[i+1] = matriz[i];
        }
        
        return aux;
    }    
     
     
     // Función insertar sobrecargada para insertar en una posición determinada matrices de números enteros
    static int[] insertar(int[] matriz, int n, int indice) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < indice; i++) {
            aux[i] = matriz[i];
        }
        aux[indice] = n;
        for (int i = indice + 1; i < aux.length; i++) {
            aux[i] = matriz[i - 1];
        }

        return aux;
    }     
     
     
    static void menu() {
        System.out.println("\nIntroduce la opción que quieras:");
        System.out.println("  1. Añadir al inicio de la matriz de enteros.");
        System.out.println("  2. Añadir en una posición de la matriz.");
        System.out.println("  3. Añadir al inicio de una matriz de números reales.");
        System.out.println("  4. Salir del programa.\n");
        System.out.print("Opción elegida: ");
    }
}
