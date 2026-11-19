package arrays;
import java.util.Arrays;
/**
 *
 * @author jvega
 */
public class A5_3_divisoresMultiplos {

    public static void main(String[] args) {
    
        int n = 48, m = 3;
        System.out.println(Arrays.toString(divisorM(n,m)));
    }     
    
    static int [] divisorM(int n, int m) {
        int divisores[] = new int[0];
        for (int i = m; i < n; i++) {
            if (n % i == 0 && i % m == 0) {
                divisores = Arrays.copyOf(divisores, divisores.length + 1);
                divisores[divisores.length - 1] = i;
            }
        }
        return divisores; 
    }    
   
 
    
    
}