
package arrays;

/**
 * Producto 
 * @author jvega
 */
public class P5_9_productoEscalar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    int a[]={1,2,3} , b[]={3,4,5};
    System.err.println("El producto escalar de los vectores es: " + 
                       escalar(a,b));  
    System.err.printf("El módulo del vector a es: %.2f %n" , modulo(a));  
    System.err.printf("El módulo del vector b es: %.2f %n" , modulo(b));
    System.out.printf("El ángulo entre a y b es: %.2f %n",
         angulo(escalar(a,b), modulo(a),modulo(b)));
    
}

static int escalar (int x[], int y[])
{
    int producto=0;
    for (int i=0; i<x.length; i++)
        producto += x[i]*y[i];
    return producto;
}
    

static double modulo (int x[])
{
    double resultado=0;
    for (int i=0; i<x.length; i++)
        resultado += x[i]*x[i];
    return Math.sqrt(resultado);
}

static double angulo (int productoXY, double moduloX, double moduloY )
{
    double resultado= productoXY/(moduloX*moduloY);
    return Math.acos(resultado)*360/(2*Math.PI);
}

}
