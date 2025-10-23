
package tp2;
import java.util.Scanner;

    


public class TP2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // ----------  Ejercicio 1  ---------------------------
      //*****Determina si un año ingressado es bisiesto*****
      /*  
         System.out.print("Ingrese un año: ");
        int año = scanner.nextInt();
         
        boolean esBisiesto = (año % 4 == 0) && (año % 100 != 0 || año % 400 == 0);
        System.out.println("El año " + año + (esBisiesto ? " es bisiesto." : " no es bisiesto."));
        
        scanner.close();
        */
      
        //-----------  Ejercicio 2  -----------------------------
        //******Determina el mayor de tres numeros enteros ingresados por el usuario***************
        
        // Pedir al usuario tres números enteros
        /*
        System.out.print("Ingrese el primer número entero: ");
        int numero1 = scanner.nextInt();
        
        System.out.print("Ingrese el segundo número entero: ");
        int numero2 = scanner.nextInt();
        
        System.out.print("Ingrese el tercer número entero: ");
        int numero3 = scanner.nextInt();
        
         // Determinar cuál es el mayor
        int mayor;
        
        if (numero1 >= numero2 && numero1 >= numero3) {
            mayor = numero1;
        } else if (numero2 >= numero1 && numero2 >= numero3) {
            mayor = numero2;
        } else {
            mayor = numero3;
        }
        
        // Mostrar el resultado
        System.out.println("El número mayor es: " + mayor);
        
        scanner.close();
        */
        
        //----------  Ejercicio 3  -------------------------
        //*********Clasificacion de Edad************************
        /*
        // Solicitar la edad al usuario
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        
        // Clasificar la etapa de vida según la tabla
        String etapa;
        
        if (edad <=0) {
            etapa = "Edad no válida";
        } else if (edad < 12) {
            etapa = "Niño";
        } else if (edad <= 17) {
            etapa = "Adolescente";
        } else if (edad <= 59) {
            etapa = "Adulto";
        } else {
            etapa = "Adulto mayor";
        }
        
        // Mostrar el resultado
        System.out.println("Su etapa de vida es: " + etapa);
        
        scanner.close();
        */
        
        //----------  Ejercicio 4  -------------------------
        //********Calculadora de Descuento según categoría. *********
        /*
        // Solicitar y validar el precio
        double precioOriginal;
        do {
            System.out.print("Ingrese el precio del producto:  ");
            precioOriginal = scanner.nextDouble();
            if (precioOriginal <= 0) {
                System.out.println("El precio debe ser mayor a 0. ");
            }
        } while (precioOriginal <= 0);
        
        // Solicitar y validar la categoría
        String categoria;
        boolean categoriaValida = false;
        
        do {
            System.out.print("Ingrese la categoría (A, B o C): ");
            categoria = scanner.next().toUpperCase();
            
            if (categoria.equals("A") || categoria.equals("B") || categoria.equals("C")) {
                categoriaValida = true;
            } else {
                System.out.println("Categoría no válida (ingrese  categoria A, B o C.)");
            }
        } while (!categoriaValida);
        
        // Calcular descuentos
        double porcentajeDescuento = 0;
        
        switch (categoria) {
            case "A": porcentajeDescuento = 10; break;
            case "B": porcentajeDescuento = 15; break;
            case "C": porcentajeDescuento = 20; break;
        }
        
        double descuento = precioOriginal * (porcentajeDescuento / 100);
        double precioFinal = precioOriginal - descuento;
        
        // Mostrar resultados
        System.out.println("\nDETALLE DE LA COMPRA");
        System.out.printf("Precio original: $%.2f%n", precioOriginal);
        System.out.printf("️Categoría: %s%n", categoria);
        System.out.printf("Descuento aplicado: %.0f%%%n", porcentajeDescuento);
        System.out.printf("Monto descontado: $%.2f%n", descuento);
        System.out.printf("PRECIO FINAL: $%.2f%n", precioFinal);
        
        scanner.close();
        */
        
         //----------  Ejercicio 5  -------------------------
         //********Suma de Números Pares ***********
         /*
         int suma = 0;
        int numero;
        
        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = scanner.nextInt();
            
            // Verificar si el número es par y no es cero
            if (numero != 0 && numero % 2 == 0) {
                suma += numero;
            }
            
        } while (numero != 0);
        
        System.out.println("La suma de los números pares es: " + suma);
        
        scanner.close();
        */
         
         //----------  Ejercicio 6  -------------------------
         //**********Contador de Positivos, Negativos y Ceros (for).***********
         /*
         int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el " + i + "° número: ");
            int numero = scanner.nextInt();
            
            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            } else {
                ceros++;
            }
        }
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Números Positivos: " + positivos);
        System.out.println("Números Negativos: " + negativos);
        System.out.println("Números Ceros: " + ceros);
        
        scanner.close();
       */
         
         //----------  Ejercicio 7  -------------------------
         //**********Validación de Nota entre 0 y 10 (do-while).**********
         /*
         int nota;
        
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = scanner.nextInt();
            
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
            
        } while (nota < 0 || nota > 10);
        
        System.out.println("Nota guardada correctamente.");
        
        scanner.close();
         */
         
         //----------  Ejercicio 8  -------------------------
         //**********Cálculo del Precio Final con impuesto y descuento.**********
         /*
       // Solicitar datos al usuario
       System.out.print("Ingrese Precio base: ");
        double precioBase = scanner.nextDouble();
        
        System.out.print("Ingrese Impuesto (Ejemplo: 10 para 10%): ");
        double impuesto = scanner.nextDouble();
        
        System.out.print("Descuento (Ejemplo: 5 para 5%): ");
        double descuento = scanner.nextDouble();
        
        // LLAMAR MÉTODO DE OTRA CLASE
        double precioFinal = CalculadoraPrecios.calcularPrecioFinal(precioBase, impuesto, descuento);
        
       System.out.printf("Precio Final: %.2f%n", precioFinal);
        scanner.close();
        */
         
         //----------  Ejercicio 9  -------------------------
         //**********Composición de funciones para calcular costo de envío y total de compra**********
         /*
         // Solicitar datos al usuario
        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = scanner.nextDouble();
        
        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scanner.nextDouble();
        
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.nextLine();
        
        // Calcular costo de envío
        double costoEnvio = CalculadorEnvio.calcularCostoEnvio(peso, zona);
        
        // Calcular total a pagar
        double totalPagar = CalculadorEnvio.calcularTotalCompra(precioProducto, costoEnvio);
        
        // Mostrar resultados
        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + totalPagar);
        
        scanner.close();
       */
         
         //----------  Ejercicio 10  -------------------------
         //**********Actualización de stock a partir de venta y recepción de productos**********
         /*
         // Solicitar datos al usuario
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = scanner.nextInt();
        
        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = scanner.nextInt();
        
        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = scanner.nextInt();
         
         // Calcular nuevo stock
        int nuevoStock = GestionStock.actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        
        // Mostrar resultado
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
        
        scanner.close();
        */
         
         //----------  Ejercicio 11  -------------------------
         //**********Cálculo de descuento especial usando variable global.**********
         /*
         System.out.print("Ingrese el precio del producto: ");
         double precioProducto = scanner.nextDouble();
         DescuentoEspecial.calcularDescuentoEspecial(precioProducto);
         */
         
        //----------  Ejercicio 12  -------------------------
        //********** Modificación de un array de precios y visualización de resultados. **********
        // a. Declarar e inicializar el array de precios
        /*
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        // b. Mostrar precios originales
        MostrarPrecios.mostrarPrecios(precios, "Precios originales:");
        // c. Modificar el precio del tercer producto (índice 2)
        precios[2] = 129.99;
        MostrarPrecios.mostrarPrecios(precios, "\nPrecios modificados:");
        */
        //----------  Ejercicio 13  -------------------------
        //**********Impresión recursiva de arrays antes y después de modificar un elemento.**********
        
         // a. Declarar e inicializar un array con los precios
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        
        // b. Usar función recursiva para mostrar precios originales
        System.out.println("Precios originales:");
        MostrarPreciosRecursivos.mostrarPreciosRecursivo(precios, 0);
        
         // c. Modificar el precio de un producto específico (tercer producto)
        precios[2] = 129.99;
        
        // d. Usar función recursiva para mostrar valores modificados
        System.out.println("\nPrecios modificados:");
        MostrarPreciosRecursivos.mostrarPreciosRecursivo(precios, 0);
        
    }
    
}
