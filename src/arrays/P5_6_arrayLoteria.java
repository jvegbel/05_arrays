
package arrays;

import java.util.Arrays;
/**
 *
 * @author jvega
 */
public class P5_6_arrayLoteria {

   public static void main(String[] args) {
      int combinacionGanadora[] = {3, 13, 25, 33, 41, 48}; 
      int apuesta[] = {3, 25, 41, 42, 45, 49};
      int aciertos [] = new int[apuesta.length];

      System.out.print("Tu apuesta ha sido: ");
      System.out.println(Arrays.toString(apuesta));
      System.out.print("La combinación ganadora ha sido: ");
      System.out.println(Arrays.toString(combinacionGanadora));
      int numeroAciertos = primitiva(combinacionGanadora, apuesta,aciertos);
      System.out.println("Aciertos: " + numeroAciertos);
      System.out.println(Arrays.toString(aciertos));
      int[] listaCorta = Arrays.copyOf(aciertos, apuesta.length-numeroAciertos);
      System.out.println(Arrays.toString(listaCorta));
      
   }  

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
    
}
