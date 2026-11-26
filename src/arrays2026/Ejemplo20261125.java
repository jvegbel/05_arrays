
package arrays2026;

/**
 *
 * @author Administrador
 */
public class Ejemplo20261125 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        System.out.println("Referencia array: " + array);
        System.out.println("Array antes de llamar a arrayMultiplicar():");
        mostrar(array);
        arrayReferencia(array);
        arrayMultiplicar(array);
        System.out.println("Array DESPUES de llamar a arrayMultiplicar():");
        mostrar(array);
        //  LLamo a la funcion arrayNuevo():
        
 //       mostrar(arrayNuevo(array));
        int[] arrayDoble = arrayNuevo(array);
        mostrar(arrayDoble);
        
    } // end Main
    

    // imprime la referencia de una matriz
    static void arrayReferencia (int[] matriz) {
        System.out.println("Referencia matriz: " + matriz);
//        for (int i = 0; i < matriz.length; i++) {
//            
//        }
    }
    
    
        // función que multiplique por 2 los valores de un array
        static void arrayMultiplicar (int[] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            matriz[i] = matriz[i]*2;
        }
    }
        
    // función que devuelve un nuevo array con el doble del valor del array que se le pasa;
    static int[] arrayNuevo(int[] matriz) {
        int[] arrayAux = new int[matriz.length];
        for (int i = 0; i < matriz.length; i++) {
            arrayAux[i] = matriz[i] * 2;
        }
        return arrayAux;
    }


        static void mostrar(int[] matriz) {
        System.out.print("[");
        for (int i = 0; i < matriz.length; i++) {
            if (i < matriz.length - 1) {
                System.out.print(matriz[i] + ",");
            } else {
                System.out.print(matriz[i] + "]\n");
            }
        }
    }
    
} // end Class
