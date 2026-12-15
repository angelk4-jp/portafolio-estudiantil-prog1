import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.awt.GraphicsEnvironment;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Laboratorio 6 - Ejercicio 5
 * Tabla de Multiplicar con for y Manejo de Excepciones
 *
 * Autor: Angel Diaz
 */
public class Ejercicio5 {

    static final BufferedReader ENTRADA =
            new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        int semilla = leerSemilla();

        String nombrePC = obtenerNombrePC();
        String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        StringBuilder tabla = new StringBuilder();

        try {
            int m;
            int l;

            if (GraphicsEnvironment.isHeadless()) {
                m = 2 + (semilla % 19);
                l = 5 + (semilla % 8);
            } else {
                String texto = JOptionPane.showInputDialog(
                        null, "Ingrese el numero de la tabla (M):");
                m = Integer.parseInt(texto);
                l = 5 + (semilla % 8);
            }

            if (m < 1 || m > 20) {
                throw new IllegalArgumentException(
                        "Error: numero fuera de rango [1-20]");
            }

            tabla.append("Tabla del ").append(m).append("\n");
            for (int i = 1; i <= l; i++) {
                tabla.append(String.format("%d x %d  = %d%n", m, i, m * i));
            }
        } catch (NumberFormatException e) {
            tabla.append("Error: entrada no numerica\n");
        } catch (IllegalArgumentException e) {
            tabla.append(e.getMessage()).append("\n");
        } finally {
            tabla.append("Proceso finalizado\n");
        }

        tabla.append("Computadora: ").append(nombrePC)
                .append(" | Fecha: ").append(fechaHora);

        mostrar(tabla.toString());
    }

    static int leerSemilla() throws Exception {
        String propiedad = System.getProperty("autograde.semilla");
        if (propiedad != null) {
            return Integer.parseInt(propiedad.trim());
        }
        String texto;
        if (GraphicsEnvironment.isHeadless()) {
            texto = ENTRADA.readLine();
        } else {
            texto = JOptionPane.showInputDialog(
                    null, "Ingrese la semilla (ultimos 3 digitos de la cedula):");
        }
        if (texto == null || texto.trim().isEmpty()) {
            texto = "0";
        }
        return Integer.parseInt(texto.trim());
    }

    static String obtenerNombrePC() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            String pc = System.getenv("COMPUTERNAME");
            return pc != null ? pc : "DESCONOCIDO";
        }
    }

    static void mostrar(String mensaje) {
        System.out.println(mensaje);
        if (!GraphicsEnvironment.isHeadless()) {
            JOptionPane.showMessageDialog(null, mensaje);
        }
    }
}
