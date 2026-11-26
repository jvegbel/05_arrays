/*
 Crear un array de enteros de 10 elementos. A cada elemento del array se le 
 asignará un número aleatorio del 0 al 5, ambos incluidos)
 */
package arrays2026;

/**
 *
 * @author Administrador
 */
public class ArrayAleatorio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declaro el array de 10 elementos
        int[] aleatorios = new int[10]; 
        
        for (int i = 0; i < aleatorios.length; i++) {
            aleatorios[i] = (int) (Math.random() * 6);
            System.out.print(aleatorios[i] + " ");
        }
    }
    
}
