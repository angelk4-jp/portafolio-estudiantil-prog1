//Nivel Basico
// Integrantes: Carlos Barria y Angel Diaz
/*
 * Fecha: 14 de septiembre de 2026
 * Número de grupo: 1
 */

public class DatosPersonales {
    public static void main(String[] args) {
        
        //Tarea 2: Declaración y asignación de variables
        String nombre = "Carlos";
        int edad = 21; 
        double estatura = 1.66; 
        boolean esInscrito = true;
        char inicial = 'C';

        //Tarea 3: Declaración de una constante
        final double PI = 3.1416;

        //Tarea 4: Imprimir variables y constante en pantalla
        System.out.println("Datos Personales");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Estatura: " + estatura);
        System.out.println("¿Está inscrito?: " + esInscrito);
        System.out.println("Inicial: " + inicial);
        System.out.println("Valor de la constante PI: " + PI);
        System.out.println();

        //Tarea 5: Operadores aritméticos
        int num1 = 15; 
        int num2 = 4;

        System.out.println("Operaciones Aritméticas");
        System.out.println("Suma (num1 + num2): " + (num1 + num2));
        System.out.println("Resta (num1 - num2): " + (num1 - num2));
        System.out.println("Multiplicación (num1 * num2): " + (num1 * num2));
        System.out.println("División (num1 / num2): " + (num1 / num2));
        System.out.println("Módulo o resto (num1 % num2): " + (num1 % num2));
        System.out.println();

        //Tarea 6: Operadores relacionales
        boolean resultado = (num1 > num2) && (num1 != 0);
        
        System.out.println("Operaciones Relacionales y Lógicas");
        System.out.println("¿num1 es mayor que num2 Y num1 es diferente de 0?: " + resultado);
    }
}