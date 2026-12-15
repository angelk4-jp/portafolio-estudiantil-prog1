import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.awt.GraphicsEnvironment;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Laboratorio 6 - Ejercicio 1
 * Clasificador de Temperatura con if/else if/else
 *
 * Autor: Angel Diaz
 */
public class Ejercicio1 {

    static final BufferedReader ENTRADA =
            new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        int semilla = leerSemilla();

        int base = (semilla % 60) - 10;
        double temp = base + (semilla % 7) * 0.5;

        String clasificacion;
        if (temp < 0) {
            clasificacion = "Congelante";
        } else if (temp < 10) {
            clasificacion = "Frio";
        } else if (temp < 20) {
            clasificacion = "Fresco";
        } else if (temp < 30) {
            clasificacion = "Templado";
        } else if (temp < 40) {
            clasificacion = "Caluroso";
        } else {
            clasificacion = "Peligroso";
        }

        String nombrePC = obtenerNombrePC();
        String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String mensaje = String.format(
                "Temperatura: %.1f \u00B0C%n"
                + "Clasificacion: %s%n"
                + "Computadora: %s | Fecha: %s",
                temp, clasificacion, nombrePC, fechaHora);

        mostrar(mensaje);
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
