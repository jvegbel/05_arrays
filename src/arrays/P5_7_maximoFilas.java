
package arrays;
import java.util.Arrays;
/**
 *
 * @author jvega
 */
public class P5_7_maximoFilas {

    public static void main(String[] args) {
        int aNN[][] = {{1,2,3,13}, {20,4,5,6},{7,-4,80,9}, {5,17}};
        aNN[3]=añadir(aNN[3], 100);
        System.out.println(Arrays.toString(maximoFilas(aNN)));
        System.out.println(Arrays.deepToString((aNN)));
        
        
    }
    
    static int [] maximoFilas(int[][] x) {
        int maximos[]= new int[x.length];
        for (int i=0; i<x.length; i++) {
           Arrays.sort(x[i]);
           maximos[i]=x[i][x[i].length-1];
        }
        return maximos;
    }
    
    static int[] añadir(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < matriz.length; i++) {
            aux[i] = matriz[i];
        }
        aux[aux.length-1]= n;
        return aux;
    }
    
} 

