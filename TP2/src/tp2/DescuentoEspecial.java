package tp2;

public class DescuentoEspecial {
    
    // Variable global - constante de descuento
    public static final double DESCUENTO_ESPECIAL = 0.10;
    
    public static void calcularDescuentoEspecial(double precio) {
        // Variable local para el descuento calculado
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;
        
        System.out.println("\n=== DESCUENTO ESPECIAL ===");
        System.out.printf("Precio original: $%.2f%n", precio);
        System.out.printf("Descuento (%.0f%%): $%.2f%n", DESCUENTO_ESPECIAL * 100, descuentoAplicado);
        System.out.printf("Precio final: $%.2f%n", precioFinal);
    }
    
    
}
