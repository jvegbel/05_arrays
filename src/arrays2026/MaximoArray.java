
package arrays2026;

/**
 *
 * @author Administrador
 */
public class MaximoArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] numeros = {1,2,3,50,4,5,6,2};
        System.out.println("El máximo de núemros es:  " + maximo(numeros));
    }
    
    static int maximo(int[] array) {
        int max = array[0];
        int posMax = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                posMax = i;
                max = array[i];
            }
        }
        System.out.println("El máximo del array está en la posición " + posMax);
        return max;
    } 
    
}
