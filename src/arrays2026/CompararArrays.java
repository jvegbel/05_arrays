
package arrays2026;

/**
 *
 * @author Administrador
 */
public class CompararArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] a = {1,2,3};
        int[] b = {1,2,3,4};
        int[] c = {1,3,2};
        int[] d = {1,2,3}; 
        System.out.println("¿a y b son iguales? " + isEquals(a, b));
        System.out.println("¿a y c son iguales? " + isEquals(a, c));
        System.out.println("¿a y d son iguales? " + isEquals(a, d));
        
        char [] letras1 = {'a', 'b' , 'c'};
        char [] letras2 = {'a', 'b' , 'c'};
        System.out.println("¿letras1 y letras2 son iguales? " + isEquals(letras1, letras2));

        
        
    }
    
    // Funcion para comparar dos arrays de enteros (No vale para arrays que no sean enteros. Ejemplo: no vale para arrasy de caracteres)
    static boolean isEquals(int[] a , int[] b) {
        boolean respuesta = true; // supongo por defecto que los arrays son iguales
        // comparo la dimension de ambos arryay
        if (a.length != b.length) {
            System.out.println("Las dimensiones de los arrays son distintas.");
            respuesta =  false;
        } else {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    //return false;
                    respuesta = false;
                    break; 
                }
            }
        }
        return respuesta;
    } 
    
    // Quiero pueda comaprar también arrays de caracteres
    static boolean isEquals(char[] a , char[] b) {
        boolean respuesta = true; // supongo por defecto que los arrays son iguales
        // comparo la dimension de ambos arryay
        if (a.length != b.length) {
            System.out.println("Las dimensiones de los arrays son distintas.");
            respuesta =  false;
        } else {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    //return false;
                    respuesta = false;
                    break; 
                }
            }
        }
        return respuesta;
    } 
    
}
