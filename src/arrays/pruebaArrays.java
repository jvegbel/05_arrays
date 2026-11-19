package examen20241212;
import java.util.Arrays;
/**
 * Producto 
 * @author jvega
 */
public class pruebaArrays {

    
     public static void main(String[] args) {
        
        int n = 1250, m = 5;
        System.out.println(Arrays.toString(divisorM(n,m)));
        int[] a = {1, 10, 2, 30, 4, 5};
        System.out.println(Arrays.toString(a));
        
        System.out.println(Arrays.toString(eliminarmayores(a,5)));
    }
    
    
    static int[] eliminarmayores(int[] matriz1, int num) {

        int[] aux = new int[0];
        for (int i = 0; i < matriz1.length; i++) {
            if (matriz1[i] <= num)
            aux = añadir(aux, matriz1[i]);
            
        }
        return aux;
    }

    static int[] añadir(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < matriz.length; i++) {
            aux[i] = matriz[i];
        }
        aux[aux.length - 1] = n;
        return aux;
    }
    
    

    
    
    static int [] divisorM(int n, int m) {
    int divisores[] = new int[0];
    for (int i = m; i < n; i++) {
        if (n % i == 0 && i % m == 0) {
        divisores = Arrays.copyOf(divisores, divisores.length + 1);
                divisores[divisores.length - 1] = i;
                //System.out.println(divisores[divisores.length - 1]);
            }
        }
        return divisores;
    }    
   
 
    
    
}