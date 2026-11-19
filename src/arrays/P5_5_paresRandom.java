package arrays;

import java.util.Arrays;
/**
 * Escribir la función int [] rellenaPares (int longitud, int fin), que crea y 
 * devuelve una tabla ordenada de la longitud especificada, que se encuentra 
 * rellena con números pares aleatorios comprendidos en el rango desde 2 hasta 
 * fin (inclusive).
 * 
 * @author jvega
 */

public class P5_5_paresRandom {

   public static void main(String[] args) {
      int matriz[] = rellenaPares(10, 100); 
      System.out.println(Arrays.toString(matriz)); 
      Arrays.sort(matriz);
      System.out.println(Arrays.toString(matriz)); 
      
      ordenarArray(matriz);
      System.out.println(Arrays.toString(matriz)); 
      
      String[] texto = new String[10]; 
      Arrays.fill(texto, "hola");
      System.out.println(Arrays.toString(texto));
   }

   
   static int[] rellenaPares(int tam, int fin) {
      int pares[] = new int[tam];

      int i = 0; 
      
      while (i < pares.length) {
         int num = (int)(Math.random()*fin + 1);
         if (num % 2 == 0) { 
            pares[i] = num;  
            i++; 
         } 
      }
      
      
      return (pares);
   }
   
   // Ordena los elementos de una matriz de mayor a menor
   static void ordenarArray(int[] matriz){
       int aux=matriz[0];
       for (int i=0; i<matriz.length; i++)
           for (int j=i+1; j<matriz.length; j++) {
               if (matriz[i] < matriz[j]) {
                    aux= matriz[i];
                    matriz[i] = matriz[j];
                    matriz[j] = aux;
               }
           }
   
   }
   
}
