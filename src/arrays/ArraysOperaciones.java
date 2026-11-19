package arrays;

/**
 * @author jvega
 */
public class ArraysOperaciones {
    public static void main(String[] args) {
    
        int matriz[] = {0, 1, 2, 3, 4, 5, 6, 7};    //Declaro e inicializo una matriz
     
    //  LONGITUD DE UN ARRAY
        // Para ver la dimensión de una matriz uso el método .length
        System.out.println("Dimensión de la matriz: " + matriz.length);
 
    //  MOSTRAR ELEMENTOS DE UN ARRAY
        // Podemos hacerlo con un for each:
        System.out.print("Elementos de la matriz con un \"for each\": ");
        for (int aux : matriz) // va metiendo en cada iteración los elementos de
                               // la matriz en una variable aux, ventaja nunca se sale de límites
            System.out.print(aux + " ");
        // Podemos hacerlo con un for convencional:
         System.out.print("\nElementos de la matriz con un \"for convencional\": ");
        for (int i = 0; i< matriz.length; i++)
            System.out.print(matriz[i] + " "); 
        
    //  RECORRER Y MODIFICAR ELEMENTOS DE UN ARRAY   
        // Vamos a aumentar a cada elemento 2 unidades
        System.out.print("\nAumento los elementos de la matriz en 2 unidades: ");
        for (int i = 0; i< matriz.length; i++) {
            matriz[i] += 2;
            System.out.print(matriz[i] + " "); 
        }
  
    //  COPIAR UNA MATRIZ    
        //Inicializo una matriz de enteros con valores
        int notas[] = {3, 5, 7, 9, 8};
        System.out.print("\n notas[]:\t");
        for (int aux : notas) 
            System.out.print(aux + " ");
        System.out.print(" \t referencia: " + notas);
        // Declaro una matriz de enteros del mismo tañaño que notas
        int resultados[] = new int[notas.length];
        // Copia los valores de notas en las mismas posiciones en resultados
        // debo hacerlo uno a uno. Aprivecho el for para ir mostrando la nueva matriz resultados
        System.out.print("\n resultados[]:\t");
        for (int i = 0; i < notas.length; i++) {
            resultados[i] = notas[i];
            System.out.print(resultados[i] + " ");
        }
        System.out.print("\t referencia: " + resultados);
        // Ahora hay dos arrays distintos con los mismos elementos (tienen distintas referencias)
        System.out.print("\nSi las comparo imprimiendo el booleano \"notas==resultados\": " + (notas==resultados));    
        System.out.print("\n");  
        
    //  COMPARAR DOS ARRAYS       
        // La comparación de dos arrays sólo dará true si tienen la misma referencia
        resultados = notas;
        System.out.print("\nSi igualo dos matrices: \"resultados = notas\" tendrán la misma referencia"); 
        System.out.print(" \n referencia notas[]:      " + notas);
        System.out.print(" \n referencia resultados[]: " + resultados);
        System.out.print("\nSi las comparo imprimiendo el booleano \"notas==resultados\": " + (notas==resultados));
        System.out.print("\n");  
              

        
    //  COMPARAR ELEMENTOS DE DOS ARRAYS        
        int matrizcopia[] = {3, 5, 7, 9, 8};
        // Voy a comparar notas y matrizcopia que la declaro con los mismos elementos que notas
        boolean iguales = true; // Parto de la premisa de que son iguales
        // Primero veo si tienen la misma dimensión, si no fuera así ya no serían iguales   
        if (notas.length != matrizcopia.length) {
            iguales = false;
            System.out.println("Las matrices tienen dimensiones diferentes");
        }
        // El siguiente for comparará uno a uno los emementos d elas dos matrices
        // Sólo se ejecutará el for si tuvieran la misma dimensión, gracias al if anterior
        for (int i = 0; iguales && i < notas.length; i++) {
            if (notas[i] != matrizcopia[i]) {
                iguales = false;
                System.out.println("Las matrices tienen elementos diferentes");
            }   
        }
        System.out.println("¿Las matrices son iguales? " + iguales);
        System.out.print("\n");  
        
//      ARRAYS EN FUNCIONES
        // Vamos a ver que ocurre al pasar un array como parámetro en una función
        int[] matrizPrueba = {0,1,2,3,4,5};
        // Imprimo la referencia de matrizPrueba[]
        System.out.print("\n matrizPrueba:  " + matrizPrueba +": ");
        // Imprimo los elementos de matrizPrueba[]
        for (int aux : matrizPrueba) 
            System.out.print(aux + " ");
        System.out.print("(Antes de llamar a la función multiplicar)");
        // Llamo a la función multiplicar con matrizPrueba y n=2 como argumentos
        int[] matrizDevuelta = multiplicar(matrizPrueba, 2);
        
        // Si ahora imprimo los valores de matrizPrueba se habrán modificado igual que los de lista
        System.out.print("\n matrizPrueba   " + matrizPrueba +": ");
        for (int aux : matrizPrueba) 
            System.out.print(aux + " ");
        System.out.print("(Después de llamar a la función multiplicar)");
        // La matriz devuelta tendrá la misma referencia que lista y matrizPrueba
        // porque realicé los cambios directamente en lista  
        System.out.print("\n matrizDevuelta " + matrizDevuelta +": ");
    }
    
//  MÉTODO PARA MULTIPLICAR POR UN NÚMERO TODOS LOS VALORES DE UN ARRAY    
    static int[] multiplicar(int[] lista, int n) {
        System.out.print("\n  lista:        " + lista +": ");
        // Imprimo desde la función los valores de lista antes de modificarlos
        for (int i = 0; i < lista.length; i++) {
            lista[i] = lista[i] * n; // Al modificar lista aquí se modificará matrizPrueba en el programa principal
        }
        return lista; // Devuelvo la matriz lista al programa principal
    }
}
