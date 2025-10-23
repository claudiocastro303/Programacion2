package tp2;

public class MostrarPreciosRecursivos {
    
    public static void mostrarPreciosRecursivo(double[] precios, int indice) {
        // Caso base: si hemos llegado al final del array
        if (indice >= precios.length) {
            return;
        }
        
        // Mostrar el precio actual
        System.out.println("Precio: $" + precios[indice]);
        
        // Llamada recursiva para el siguiente elemento
        mostrarPreciosRecursivo(precios, indice + 1);
    }
    
}
