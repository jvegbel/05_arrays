
package arrays;

/**
 * Producto 
 * @author jvega
 */
public class Arrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    int a[]={1,2,3} , b[]={3,4,5};
    int producto=escalar(a,b);
    System.err.println("El producto escalar de los vectores es: " + 
                       producto);  
    System.err.println("El modulo del vector a es: " + modulo(a));  
    System.err.println("El modulo del vector b es: " + modulo(b));
    double anguloGrados = angulo(escalar(a,b), modulo(a),modulo(b));
    System.err.println("El angulo entre a y b es: " + anguloGrados);
    //byte corto=127;
    //corto++;
    //corto++;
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
    //return Math.acos(resultado)*360/(2*Math.PI);
    return Math.toDegrees(Math.acos(resultado));
}

    static String toString(int primer12) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static String toString(int[] arrayPar) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
