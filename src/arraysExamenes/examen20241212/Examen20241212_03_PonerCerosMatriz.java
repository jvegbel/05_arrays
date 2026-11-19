
package arraysExamenes.examen20241212;
import java.util.Arrays;
import java.util.Random;

/**
 *
 * @author jvega
 */
public class Examen20241212_03_PonerCerosMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int prueba[][] = {{6, 2, 4, 9, 1}, 
                  {6, 8, 9,10,12},
                  {9, 2, 5, 9, 3}, 
                  {5, 6,21,24, 24}
                 };
        System.out.println("Matriz: " + prueba);
        System.out.println(Arrays.deepToString(prueba));
        anulaMultiplos(prueba);
        System.out.println("Matriz: " + prueba + " - después de aplicar anulaMultiplos()");
        System.out.println(Arrays.deepToString(prueba));
        
    }

    static void anulaMultiplos(int matriz[][]) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
              if (matriz[i][j]%3 == 0 && j%2 == 0) {
                  matriz[i][j]=0;
              }
            }
        }
    }
    
}
