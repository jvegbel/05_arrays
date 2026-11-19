package arrays;
import java.util.Scanner;
import java.util.Arrays;
import javax.swing.text.html.HTML;
/**
 * Producto 
 * @author jvega
 */
public class A5_2_matriz3D {



   /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][][] agenda  = {
                                       {
                                         {1,2},
                                         {2,3},
                                         {4,1},
                                         {0,2},
                                         {1,0},
                                         {0,2},
                                         {3,2}   
                                       },
                                       {
                                         {1,2},
                                         {2,3},
                                         {4,3},
                                         {0,5},
                                         {1,0},
                                         {0,0},
                                         {0,7}   
                                       },
                                       {
                                         {0,2},
                                         {0,3},
                                         {5,1},
                                         {0,2},
                                         {0,0},
                                         {3,2},
                                         {3,2}   
                                       },
                                       {
                                         {1,2},
                                         {2,3},
                                         {4,1},
                                         {0,2},
                                         {1,0},
                                         {0,4},
                                         {3,3}   

                                       }
                                     };
        System.out.println("Horas de estudio el martes de la 3ª semana: "+ agenda[2][1][0]);
        System.out.println("Horas de juego el miércoles de la 1ª semana: "+ agenda[0][2][1]);
        
        System.out.println(Arrays.deepToString(agenda));
        
        String productos[] = {"papel", "impresora", "color"};
         
        String catalogo[][] = new String[3][0];
    
        Scanner leeTexto = new Scanner(System.in);
        boolean seguir; 
        for (int i=0; i<3; i++) {
            System.out.print("Introduce tipos de "+productos[i]);
            seguir = true;    
//            do {     
//                System.out.print("Introduce tipo de "+  productos[i] + " "+(i+1));
//                
//                catalogo
//                if ()
//               
//            } while (seguir);
        }
        


    }
}