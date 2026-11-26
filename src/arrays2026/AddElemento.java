
package arrays2026;

/**
 *
 * @author Administrador
 */
public class AddElemento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] datos = {1,2,3,4}; 
        // add(datos,7) -> {1,2,3,4,7}
        int[] nuevoArray = add(datos,10);
        mostrar(nuevoArray);
        
    }
    
    static int[] add(int[] array, int elemento) {
        // Creo un array con un elemento más que el array original
        int[] nuevoArray = new int[array.length+1];
        for (int i = 0; i < array.length ; i++) {// Realizo la copia del array original
            nuevoArray[i] = array[i];
        }
        // Añado "elemento" a la última posición del nuevo array
        nuevoArray[nuevoArray.length-1] = elemento;
        return nuevoArray;
    
    }
    

    // función para mostrar un array de enteros (Si quiero que sea de otra cosa tengo que sobrecargarlo)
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

}
