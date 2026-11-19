
package arrays;

/**
 *
 * @author jvega
 */
public class ArraysReferencias {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int notas[] = {1,2,3,4,5}; // Creamos la matriz nota que tendrá una referencia
        int resultados[] ={1,2,3,4,5}; // Creamos la matriz nota que tendrá otra referencia distinta  a notas
        System.out.println("Vemos que notas y resultados tienen los mismos valores pero");
        System.out.println("referencias diferentes.");
        for (int num : notas)
            System.out.print(num + " " );
        System.out.println("Referencia notas: " + notas);  //al imprimir vemos que tienes dos referencias distintas aunque tena valores iguales 
   
        for (int num : resultados)
            System.out.print(num + " " );
        System.out.println("Referencia resultados: " + resultados);
        // Ahora reescribo los valores de la matriz resultados todos a 6
        System.out.println(" " ); 
        System.out.println("Ahora reescribo los valores de la matriz resultados todos a 6.");
        System.out.println("La referencia de resultado no cambia auqnue cambie sus valores");
        for (int i=0; i<5;i++)
            resultados[i] = 6;
        for (int num : resultados)
            System.out.print(num + " " ); 
         System.out.println("Referencia resultados: " + resultados);
         System.out.println(" " ); 
        // Si ahora digo que resultados = notas, lo que hago es cambiar la refencia a resultados y 
        // apuntará a la misma referencia que notas (serán la misma matriz)
        // Los valores antiguos de resultados quedarán sin referencia y el recolector de basura los borrará
        resultados =notas;
        System.out.println("Si ahora digo que resultados = notas, le cambio la refencia a resultados y");
        System.out.println("apuntará a la misma referencia que notas (serán la misma matriz)");
        
        System.out.println(notas +": Referencia notas" );
        System.out.println(resultados+ ": Referencia resultados");
        for (int i=0; i < notas.length; i++)
        System.out.println("resultados [" +i+"]:" +resultados[i] + "  notas [" +i+"]:" + notas[i]);
        
        System.out.println(" " ); 
        notas = null; //Borramos referencia de Matriz
        //Si ahora apuntamos a null notas se quedará sin referencia pero resultados seguirá
        //teniendo la antigua referencia de notas
        
        System.out.println("Si ahora apuntamos a null notas se quedará sin referencia pero resultados seguirá");
        System.out.println("teniendo la antigua referencia de notas");
        System.out.println("Referencia notas: " + notas);
        System.out.println("Referencia resultados: " + resultados);
        
        System.out.println(" " ); 
        resultados =notas; 
        System.out.println("Si ahora igualo resultados a notas se quedará también sin referencia");

        System.out.println("Referencia resultados: " + resultados); 
    }
    
}
