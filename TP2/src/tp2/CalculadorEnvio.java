package tp2;


public class CalculadorEnvio {
    
    // a. Método para calcular costo de envío
    public static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) {
            return peso * 5;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            return peso * 10;
        } else {
            System.out.println("Zona no válida. Usando tarifa Nacional por defecto.");
            return peso * 5;
        }
    }
    
    // b. Método para calcular total de la compra
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }
   
    
}
