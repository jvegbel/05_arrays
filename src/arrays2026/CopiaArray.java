
package arrays2026;

/**
 *
 * @author Administrador
 */
public class CopiaArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] palabras = {"pepe", "juan", "ana", "maria", "luisa"};
        String[] nuevoArray = copiaArray(palabras);
        System.out.println("Array copia: " + nuevoArray);
        mostrar(nuevoArray);
        
    }
    
    static String[] copiaArray (String[] array) {
        String[] copia = new String[array.length]; // Creo una array de la mimsa dimension que array
        for (int i = 0; i < array.length; i++) { // copia los valores uno a uno de array a copia
            copia[i] = array[i];
        }
        return copia;       
        
        
    }
    
    // función para mostrar un array de enteros (Si quiero que sea de otra cosa tengo que sobrecargarlo)
        static void mostrar(String[] matriz) {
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
