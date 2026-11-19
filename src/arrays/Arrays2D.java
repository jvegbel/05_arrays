
package arrays;
import java.util.Arrays;
//import arrays.Chuleta;
/**
 *
 * @author jvega
 */
public class Arrays2D {

   public static void main(String[] args) {
      int prueba2D[][] = {{1,2,3}, {4,5,6},{7,8,9}};
      int[] a = new int[0];
            System.out.println(Arrays.deepToString(prueba2D));
      System.out.println(Arrays.toString(prueba2D[1]));
      Chuleta.añadir(a,2);
      /* int aciertos [] = new int[apuesta.length];

      System.out.print("Tu apuesta ha sido: ");
      System.out.println(Arrays.toString(apuesta));
      System.out.print("La combinaciÃ³n ganadora ha sido: ");
      System.out.println(Arrays.toString(combinacionGanadora));
      int numeroAciertos = primitiva(combinacionGanadora, apuesta,aciertos);
      System.out.println("Aciertos: " + numeroAciertos);
      System.out.println(Arrays.toString(aciertos));
      int[] listaCorta = Arrays.copyOf(aciertos, apuesta.length-numeroAciertos);
      System.out.println(Arrays.toString(listaCorta)); */
      
   }  

   /*
   static int primitiva(int apuesta[], int[] combinacionGanadora, int[] x)  {
      int aciertos = 0;
      for (int a : apuesta) { 
         if (Arrays.binarySearch(combinacionGanadora, a) >= 0) { 
            x[aciertos]=a;
            aciertos++; 
         }
      }
      return (aciertos);
   }
*/
    
}
