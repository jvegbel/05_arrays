package arrays;
import java.util.Scanner;
/**
 * Introduce por teclado un número n; a continuación, solicita al usuario que 
 * teclee n números. Realiza la media de los números positivos, la media de los 
 * negativos y cuenta el número de ceros introducidos.
 * Calcula la media de los números que ocupen las posiciones parres del vector 
 * que hayas definido. Lo mismo para las impares.
 * @author jvega
 */
public class P5_3_mediasCeros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Escriba n: ");
      int n = sc.nextInt(); 
      int numeros[] = new int[n]; 
      int sumaPositivos = 0, 
              contPositivos = 0, 
              sumaNegativos = 0, 
              contNegativos = 0, 
              contCeros = 0; 

      for (int i = 0; i < numeros.length; i++) { 
         System.out.print("Introduzca un número: ");
         numeros[i] = sc.nextInt();
      }
      
      for (int x : numeros) { 
         if (x == 0) { 
            contCeros++; 
         } else {
            if (x > 0) { 
               sumaPositivos += x; 
               contPositivos++; 
            } else {
               sumaNegativos += x; 
               contNegativos++;
            }
         }
      }
      
      if (contPositivos == 0) {
         System.out.println("Imposible realizar la media de los positivos");
      } else {
         System.out.println("Media de los positivos: "
                 + (double) sumaPositivos / contPositivos);
      }

      if (contNegativos == 0) {
         System.out.println("Imposile realizar la media de los negativos");
      } else {
         System.out.println("Media de los negativos: "
                 + (double) sumaNegativos / contNegativos);
      }
      System.out.println("Cantidad de ceros: " + contCeros);
    }
    
}
