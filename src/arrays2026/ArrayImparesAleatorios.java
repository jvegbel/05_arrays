/*
 Crear un array de enteros de 20 elementos. A cada elemento del array se le 
 asignará un número aleatorio del 0 al 7, ambos incluidos, solo a las posiciones 
 impares. En caso de ser el ínidice par se pondrá el varlos de la posición que ocupa)
 */
package arrays2026;

/**
 *
 * @author Administrador
 */
public class ArrayImparesAleatorios {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] aleatorios = new  int[20];
        
        for (int i = 0; i < aleatorios.length; i++) {
            if (i%2 == 0) {
                aleatorios[i] = i;
            } else {
                aleatorios[i] = (int) (Math.random() * 21 );
            }
            
            System.out.print(aleatorios[i] + " ");
        }
    }
    
}
