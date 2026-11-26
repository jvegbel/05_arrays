
package arrays2026;

/**
 *
 * @author Administrador
 */
public class ConceptosArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
//        int[] notas = new int[22];
//        notas[0] = 4;
//        
//        System.out.println(notas[0]);
//        System.out.println("Refenrecia notas: " + notas);
        
        double[] alturas = new double[30];
        
        System.out.println("Referencia alturas: " +alturas);
        
//        int[] anchuras = new int[4];
//        anchuras[0]= 10;
//        anchuras[1]= 12;
//        anchuras[2]= 1;
//        anchuras[3]= 7;
          
        int[] anchuras = {10,12, 1,7};
        System.out.println("Anchuras: " + anchuras);
        int[] wide = {1,1,3,4};
        System.out.println("Wide: " + wide);
        
        int[] valores = anchuras; 
        wide = anchuras;
        System.out.println("Anchuras: " + anchuras);
        System.out.println("valores: " + valores);
        
        System.out.println(valores[0]);
        valores[0] = 30;
        
        System.out.println(anchuras[0]);
        
        String[] palabras = new String[5];
        System.out.println(palabras[0]);
        
        valores = null;
        System.out.println("Anchuras: " + anchuras);
        System.out.println("valores: " + valores);

        int[] notas = {4, 5, 6, 7, 8,9,1,3,4,5,6,7,8,9,8,0};
        System.out.print("[" + notas[0]);
        System.out.print(" " + notas[1]);
        System.out.print(" " + notas[2]);
        System.out.print(" " + notas[3]);
        System.out.print(" " + notas[4] + "]\n");
        
        System.out.println("Numero de elementos de notas: " + notas.length);
        
        
        
        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i] + " ");
        }
        
        // voy a reescribir las notas
        for (int i = 0; i < notas.length; i++) {
            notas[i] = notas[i] + 1;  // notas[i] += 1; 
        }
        


        
        
    }
    
}
