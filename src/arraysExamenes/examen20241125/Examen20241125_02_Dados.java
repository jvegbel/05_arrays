
package arraysExamenes.examen20241125;

import java.util.Arrays;
import java.util.Random;
/**
 *
 * @author jvega
 */
public class Examen20241125_02_Dados {

    public static void main(String[] args) {
        int[] tiradas = new int[0];
        Random random = new Random();
        int contador12 = 0; // Cunado encuentra un 12 aumentará el contador
        int indicePrimer12 = -1; // Guardaré en que tirada saldrá el primer 12. Doy un valor para que no de error ya que 
                                 // al estar el incremento en un if podría ocurrir que nunca se incrementase y el programa
                                 // no podría imprimirlo si no tiene ningún valor
        int tiradaActual = 0; // Llevo la cuenta de en que tirada de dados estoy

        while (contador12 < 2) { // Cuando encuentre el 2º 12 el contador hará falsa la evaluación del while y se acabará
            int valorTiradaDado = random.nextInt(12) +1 ; // Guardo el número aleatorio para luego meterlo en el vector
            tiradaActual++; // Cada vez que tiro el dado (genero un random) aumento el contador

            if (valorTiradaDado == 12) { // Ha salido un 12
                contador12++;   // aumento el contador que lleva la cuenta de cuantos 12 han salido
                if (contador12 == 1) { // Cuando sale el primer doce (contador = 1) me anoto el número de tirada
                    indicePrimer12 = tiradaActual;
                }
                if (contador12 == 2) { // Cuando sale el segundo 12 (contador = 2) 
                    break;             // salgo del while y me evito que se añada ese 12 a la matriz tirada
                }
            }
            tiradas = añadir(tiradas,valorTiradaDado); // Reescribo la matriz tiradas con el nuevo valor añadido
        }

        System.out.println("Tiradas: " + Arrays.toString(tiradas)); // Imprimo los valores de las tiradas guardados en esta matriz
        System.out.println("El primer 12 salió en la tirada número: " + indicePrimer12);
    }
    
        
        // Método añadir que ya hicimos en clase  devuelve un vector aumentando en 1 la dimensión de la matriz
        // que se le pasa como parámetro y con el valor "n" en la última posición (posición nueva) 
        static int[] añadir(int[] matriz, int n) {
        int[] aux = new int[matriz.length + 1];
        for (int i = 0; i < matriz.length; i++) {
            aux[i] = matriz[i];
        }
        aux[aux.length-1]= n;
        return aux;
    }

}

    

