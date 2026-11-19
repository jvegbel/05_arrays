
package arrays;
import java.util.Arrays;
import java.util.Scanner;
/**
 * Leer y almacenar n n√∫meros enteros en un vector. A partir de los datos de este
 * vector  se construir√°n dos vectores: uno con los elementos pares y otro con los
 * impares. Mostrar dichos vectores pares e impares ordenados.
 * Pista: Usar  Arrays.copyOf()
 * @author jvega
 */
public class P5_8_arrayParImparAÒadir {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int datos[]; 
      int par[] = new int[0]; 
      int impar[] = new int[0]; 

      System.out.print("Introduzca cuantos elementos quieres para la matriz a estudiar: ");
      int n = sc.nextInt(); 
      datos = new int[n]; 

      for (int i = 0; i < datos.length; i++) {
         System.out.print("Introduzca un n˙mero: ");
         datos[i] = sc.nextInt();
      }
      
      for (int numero: datos) {
         if (numero % 2 == 0) { 
            par = aÒadir(par, numero);
         } else {
            impar = aÒadir(impar, numero);
         }
      }

      Arrays.sort(par);
      Arrays.sort(impar);
      
      System.out.println("Pares: " + Arrays.toString(par));
      System.out.println("Impares: " + Arrays.toString(impar));
   }
   
    static int[] aÒadir(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < matriz.length; i++) {
            aux[i] = matriz[i];
        }
        aux[aux.length-1]= n;
        return aux;
    }

}
