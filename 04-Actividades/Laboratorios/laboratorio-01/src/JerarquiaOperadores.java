// JerarquiaOperadores
//Nivel Intermedio
// Integrantes: Carlos Barria y Angel Diaz

/*
 * Fecha: 14 de septiembre de 2026
 * Número de grupo: 1
 */

// Tarea 1: Estructura básica del programa
public class JerarquiaOperadores {
    public static void main(String[] args) {
        
        //Tarea 2 y 3: Jerarquía básica
        
        /* 
         * Tarea 2: Cálculo a mano
         * Expresión: 10 + 5 * 2 - 8 / 4
         * 1. Multiplicación y división : 5 * 2 = 10, y 8 / 4 = 2.
         *    La expresión queda: 10 + 10 - 2
         * 2. Suma y resta : 10 + 10 = 20.
         * 3. Finalmente: 20 - 2 = 18.
         * Resultado calculado a mano = 18.
         */
        
        //Tarea 3: Cálculo en Java
        int resultado = 10 + 5 * 2 - 8 / 4;
        System.out.println("El resultado es: " + resultado);


        // Tarea 4: Expresiones con paréntesis y variables ---
        int a = 4, b = 3, c = 2;
        int resultadoTarea4 = (a + b) * c - a / b;
        

        System.out.println("El resultado de (a + b) * c - a / b es: " + resultadoTarea4);
        
        /*
         * Tarea 4: Explicación del orden de resolución
         * Valores: a = 4, b = 3, c = 2. Expresión original: (4 + 3) * 2 - 4 / 3
         * 1. Paréntesis : Tienen la mayor prioridad. Se resuelve (4 + 3) = 7. 
         *    La expresión queda: 7 * 2 - 4 / 3
         * 2. Multiplicación y División /: Tienen el mismo nivel, se hacen de izquierda a derecha.
         *    - Multiplicación: 7 * 2 = 14
         *    - División: 4 / 3 = 1 (¡Ojo aquí! Como 'a' y 'b' son enteros, Java hace una división entera y descarta los decimales, por eso da 1 y no 1.33).
         *    La expresión queda: 14 - 1
         * 3. Resta : Se resuelve al final. 14 - 1 = 13.
         */


        //Tarea 5: Operadores relacionales y lógicos
        int x = 6, y = 3, z = 2;
        boolean resultadoBooleano = (x > y) && (z < y);
        
        System.out.println("El resultado de la expresión booleana es: " + resultadoBooleano);
    }
}