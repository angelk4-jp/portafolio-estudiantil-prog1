public class PruebaVehiculo {
    public static void main(String[] args) {
        
        //Tarea 3: Creación del primer objeto y asignación de valores
        Vehiculo miAuto = new Vehiculo();
        miAuto.marca = "Toyota";
        miAuto.modelo = "Corolla";
        miAuto.anio = 2024;
        miAuto.precio = 18500.0;

        //Tarea 4: Mostrar en pantalla los atributos del primer objeto
        System.out.println("--- Vehículo 1 ---");
        System.out.println("Marca: " + miAuto.marca);
        System.out.println("Modelo: " + miAuto.modelo);
        System.out.println("Año: " + miAuto.anio);
        System.out.println("Precio: $" + miAuto.precio);

        //Tarea 5 Reto final: Segundo objeto y comparación
        
        // 1. Crear el segundo objeto con datos distintos
        Vehiculo auto2 = new Vehiculo();
        auto2.marca = "Honda";
        auto2.modelo = "Civic";
        auto2.anio = 2023;
        auto2.precio = 22000.0; // Precio más alto que el auto1

        System.out.println("Vehículo 2");
        System.out.println("Marca: " + auto2.marca);
        System.out.println("Modelo: " + auto2.modelo);
        System.out.println("Año: " + auto2.anio);
        System.out.println("Precio: $" + auto2.precio);
        System.out.println();

        // 2. Comparar cuál tiene el precio más alto usando sentencias
        System.out.println("Resultado de la Comparación");
        
        if (miAuto.precio > auto2.precio) {
            System.out.println("El " + miAuto.marca + " tiene el precio más alto.");
        }
        
        if (auto2.precio > miAuto.precio) {
            System.out.println("El " + auto2.marca + " tiene el precio más alto.");
        }
    }
}