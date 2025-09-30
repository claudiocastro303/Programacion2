package holamundo;
import java.util.Scanner;
public class Holamundo {

 
    public static void main(String[] args) {
         System.out.println("hola  Java!!!");
        
         // Inciso 3
         /*
         String nombre  = "Claudio";
         int edad  = 45;
         double altura = 1.65  ;
         boolean estudiante =true;
         System.out.println(nombre);
         System.out.println(edad);
         System.out.println(altura);
         System.out.println(estudiante);
         */
         
         //inciso 4
         /*
         // Crear objeto Scanner para leer entrada
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar y capturar nombre
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
        
        // Solicitar y capturar edad
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        
        // Mostrar resultados
        System.out.println("\n--- Datos Ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        
        // Cerrar Scanner
        scanner.close();
         */
         
         //Inciso 5
         /*
         Scanner scanner = new Scanner(System.in);
        
        // Solicitar los dos números
        System.out.print("Ingrese el primer número entero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingrese el segundo número entero: ");
        int num2 = scanner.nextInt();
        
        // Realizar operaciones
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        double division = (double) num1 / num2;  // Conversión a double para decimales
        
        // Mostrar resultados
        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + num1 + " + " + num2 + " = " + suma);
        System.out.println("Resta: " + num1 + " - " + num2 + " = " + resta);
        System.out.println("Multiplicación: " + num1 + " * " + num2 + " = " + multiplicacion);
        System.out.println("División: " + num1 + " / " + num2 + " = " + division);
        
        scanner.close();
        */
         
        //Inciso 6
         //System.out.println("Nombre: Juan Pérez\nEdad: 30 años\nDirección: \"Calle Falsa 123\"");
         
         //inciso 8
         /*
         Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();
        
        // a) División con enteros
        int divisionEntera = num1 / num2;
        System.out.println("\n--- División con enteros (int) ---");
        System.out.println(num1 + " / " + num2 + " = " + divisionEntera);
        
        // b) División con decimales
        double divisionDecimal = (double) num1 / num2;
        System.out.println("\n--- División con decimales (double) ---");
        System.out.println(num1 + " / " + num2 + " = " + divisionDecimal);
        
        scanner.close();
       */
         
         //inciso 9
         /*
        Scanner scanner = new Scanner(System.in); 
        System.out.print("Ingresa tu nombre: "); 
        String nombre = scanner.nextLine(); // CORRECCIÓN
        System.out.println("Hola, " + nombre); 
        */
        
        int a = 5;  
int b = 2;  
int resultado = a / b; 
System.out.println("Resultado: " + resultado); 
        System.out.println(a);
    }
    
}
