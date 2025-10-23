package tp2;


public class CalculadoraPrecios {
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
     return precioBase * (1 + (impuesto / 100) - (descuento / 100));
    }
}

