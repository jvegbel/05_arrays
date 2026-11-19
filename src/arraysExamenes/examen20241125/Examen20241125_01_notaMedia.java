package arraysExamenes.examen20241125;
import java.util.Arrays;
import java.util.Locale;
//import arrays.Chuleta;
/**
 * @author jvega
 */
public class Examen20241125_01_notaMedia {
    public static void main(String[] args) {
        int[] a = new int[0];
         System.out.println(Arrays.toString(arrays.Chuleta.añadir(a,2)));
        Locale.setDefault(Locale.US); // Establecer el Locale a US para que lea y escriba decimales con puntos en vez de comas
        // Inicializo una matriz [4]x[5] (Tiene 4 filas y cada fila tiene 5 elementos)
        int notas[][] = {{6,2,4,9,1}, 
                         {0,8,8,10,2},
                         {9,2,5,9,3}, 
                         {5,1,1,1,4}};
        // Inicializo una matriz con tantos elementos String como filas tiene notas,  es decir 4.
        String[]  alumnos = {"Juan", "Pedro", "Ana","Luis"};
        /* Si, por ejemplo, quiero imprimir el nombre del alumno en el índice "i"
           y las notas del alumno en ese índice "i" 
           Nombre del alumno en el índice "i": alumnos[i]
           Notas del alumno en la posición "i" (alumnos[i]): notas[i] (es el vector de notas correspondiente a la fila "i"
           Si quiero imprimir las notas de todos los alumnos haré un for que recorra simultaneamente alumnos y notas
        // notas.length es el número de filas que tiene la matriz notas ([4]x[5]), es decir 4 */
        System.out.println("Notas de cada alumno:");
        for (int i=0; i<notas.length; i++)
            System.out.println("\t"+alumnos[i] + ":\t " + Arrays.toString(notas[i])); /* Los imprimo juntos 
            pongo tabuladores "\t" para que quede más elegante. 
            notas[i] es un vector con todas las notas del alumno "i, por eso debo usar el método Arrays.toString */
        
         System.out.println("\nNotas medias de cada alumno:");
        double [] medias = notaMedia(notas); /* Guardo las notas medias (vector que devuelve notaMedia(notas) en el
        vector Medias, debe ser double porque las medias no son enteras */
        
        
        
        for (int i =0; i<notas.length; i++)         // 
           System.out.printf("\tNota de %s = %.1f \n", alumnos[i], medias[i]);
        
        /*
        Para imprimir con formato uso System.out.printf y dentro pongo una cadena de texto en comillas, 
        dentro del texto entre comilla donde quiero que apareca el número con formato pongo %.1f (para double), o %s (para Strings)
        y luego en vez de un "+" como hacía con System.out.print pongo una coma y el valor de las variables en el orden que 
        quiero que aparezcan
        */
        

        double mediaCurso = mediaDescartar(medias );
        System.out.printf("Nota media curso: %.1f \n",mediaCurso );
    }    
    
    /* Función notaMedia con las medias de las notas del vector que se le pasa como parámetro.
       Devuelve un vector double para que no se trunquen los resultados
    */
    static double[] notaMedia(int notas[][]) {
        double media[] = new double[notas.length];
        /* Inicializo un vector de dimensión igual a las filas
        de la matriz que paso como parámetro, debe valer para cualquier matriz bidimensional NxM 
        Me creo la función mediaDescartar que descarte el primer valor y el último de un vector y halle la media del resto */
        for (int i = 0; i < notas.length; i++) /* En cada posición de media meto la media de cada fila
            recordar que notas[i] es un vector de dimensión notas[i].length (columnas de la matriz notas), mientras que
            notas.length es el número de filas de la matriz notas
         */ {
            media[i] = mediaDescartar(notas[i]);
            /* Añado en cada posición de la matriz  media, el valor devuelto por mediaDescartar
            vuelvo a recordar que irá calculando la media de cada fila: notas[i] es contiene el vector de la fila "i"
            */
        } // Fin del for
        return media; // Devuelvo un vector con las notas medias de cada fila de notas[][]
    }
    
    // Función media que destacarta la nota más baja y más alta de cada alumno
    static double mediaDescartar (int x[]){ // Tengo que devolver un vector double para que no se trunque los valores de las medias 
        double media=0;                     // declaro media como double para que no se trunquen los valores
        Arrays.sort(x);                   // Ordeno las filas para  descartar el valor 1º y el último
        for (int i =1; i<x.length-2; i++) { /* Calulo la media sin contar el valor 1º ni el último
                                               por eso empiezo en 1 y acabo en x.length-2 */                               
            media += x[i];                  // Voy añadiendo a suma todos los valores menos el 1º y el último
        }
        return media/(x.length-2);          /* Devuelvo la media el (-2) es porque he quitado dos valores, 
                                               he sumado dos valores menos que la dimensión del la matriz x */
    }
    
    /* Sobrecargo la función mediaDescartar para que me valga para una matriz de double, 
       si no me daría error porque la mediaDescartar de arriba sólo admite matrices de enteros
       Además la nota media del curso es un único valor, así que debe devolver un valor double simple, 
       no una matriz como en el caso anterior.
    */
    static double mediaDescartar (double x[]){
        double media=0;
        Arrays.sort(x);
        for (int i =0; i<x.length-2; i++) 
            media += x[i+1];
        return media/(x.length-2);
    }
    
}
