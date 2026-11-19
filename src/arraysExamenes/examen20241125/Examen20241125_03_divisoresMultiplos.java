package arraysExamenes.examen20241125;
import java.util.Arrays;
/**
 *
 * @author jvega
 */
public class Examen20241125_03_divisoresMultiplos {

    public static void main(String[] args) {
    
        int n = 250; // Número del que quiero sacar los divisores
        int m = 5;   // Además Los dividores deben ser múltiplos de este valor
        // Imprimo el vector devuelto por la función divisorM(n,m)) con los divisores
        // de n (en este caso 250) que son múltiplos de m (en este caso 5)
        System.out.println(Arrays.toString(divisorM(n,m)));  // llamo a la función divisorM e imprimo la matriz devuelta
        
    }     
    
    static int [] divisorM(int n, int m) {
        // n: Número del que quiero calcular los divisores
        // m: Los divisores de n deben ser a su vez multiplos de este número (m)
        int divisores[] = new int[0]; // Si no encuentro ningún divisor de m, la matriz no contendría elementos
        for (int i = m; i < n; i++) { // Podía haber empezado en 1, pero empiezo en m porque es el múltiplo más pequeño que hay
            if (n % i == 0 && i % m == 0) { // La codición es simple: si el número "i" divide a m y a nm es lo que estoy buscando
                divisores = Arrays.copyOf(divisores, divisores.length + 1); // cuando se verifica n % i == 0 && i % m == 0
                // significa que he encontrado un divisor de m múltiplo de n, aumento la dimensión de la matriz divisores e 1.
                // Creo una copia de divisores con un elemento extra al final (añade cero por defecto)
                divisores[divisores.length - 1] = i;  // Cambio el cero de la última posición por el valor nuevo que cumple
                                                      // las Condiciones
            }
        }
        return divisores; // Devuelvo una matriz con tantos elementos como divisores de m que a la vez son múltiplos de  n
    }    
}
   
