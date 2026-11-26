
package arrays2026;

/**
 *
 * @author Administrador
 */
public class ChuletaExamen {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    } // end Main
    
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
