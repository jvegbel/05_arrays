package arrays;

import java.util.Arrays;
/**
 * Definir una función que tome como parámetros dos vectores, el 1º  con los 6 
 * números de una apuesta de la primitiva, y el 2º (ordenad0) con los 6 números 
 * de la combinación ganadora. La función devolverá una matriz con los números
 * acertados.
 * @author jvega
 */
public class P5_6b_loteriaDevuelveVector {

   public static void main(String[] args) {
      int combinacionGanadora[] = {3, 13, 25, 33, 41, 48}; 
      int apuesta[] = {3, 25, 41, 42, 45, 49};
      int aciertos [];

      System.out.print("Tu apuesta ha sido: ");
      System.out.println(Arrays.toString(apuesta));
      System.out.print("La combinación ganadora ha sido: ");
      System.out.println(Arrays.toString(combinacionGanadora));
      aciertos = primitiva(combinacionGanadora, apuesta);
      System.out.println("Has acertado los siguientes números: "+ Arrays.toString(aciertos));
      System.out.println("Número de aciertos: " + aciertos.length);
   }  

   static int [] primitiva(int apuesta[], int[] combinacionGanadora)  {
      int aciertos[];
      int x[] = new int[0];
      for (int a : apuesta) { 
         if (Arrays.binarySearch(combinacionGanadora, a) >= 0) { 
            x = Arrays.copyOf(x, x.length+1);
            x[x.length-1] = a; 
            System.out.println(x);
         }  
      }
      aciertos=x;
      return (aciertos);
   }
    
}
