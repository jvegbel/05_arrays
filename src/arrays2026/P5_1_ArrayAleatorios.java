
package arrays2026;

/**
 *
 * @author Administrador
 */
public class P5_1_ArrayAleatorios {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declaro un array de 10 elementis enteros
        int[] enteros = new int[10];
        int suma = 0;
        for (int i = 0; i < enteros.length; i++) {
            enteros[i] = (int)(Math.random()* 100 + 1);
            suma += enteros[i];
        }
        
        mostrar(enteros);
        
        int[] prueba = {1,2,3,4,9};
        mostrar(prueba);
        System.out.println("");
        System.out.println(prueba[prueba.length-1]);
        
        double[] reales = {1,2,3,4,5};
        mostrar(reales);
        
//        char[] letras = {'a', 'b', 'c'};
//        mostrar(letras);
//        
    }
    
    static void mostrar(int[] matriz) {
        System.out.print("[");
        for (int i = 0; i < matriz.length; i++) {
            if (i < matriz.length -1)
                 System.out.print(matriz[i] + ",");
            else
                System.out.print(matriz[i] + "]\n");

    }
    }
    
    static void mostrar(double[] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(matriz[i] + " ");
        }
    }

        
    
    
}
