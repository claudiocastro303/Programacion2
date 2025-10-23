package tp2;

public class MostrarPrecios {
    
    public static void mostrarPrecios(double[] precios, String titulo) {
        System.out.println(titulo);
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
    }
    
}
