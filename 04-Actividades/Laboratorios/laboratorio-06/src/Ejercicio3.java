import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.awt.GraphicsEnvironment;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Laboratorio 6 - Ejercicio 3
 * Suma de Serie con while
 *
 * Autor: Angel Diaz
 */
public class Ejercicio3 {

    static final BufferedReader ENTRADA =
            new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        int semilla = leerSemilla();

        int n = 5 + (semilla % 10);
        int k = 2 + (semilla % 8);

        int sumaTotal = 0;
        StringBuilder serie = new StringBuilder();
        int i = 1;
        while (i <= n) {
            if (i > 1) {
                serie.append(", ");
            }
            serie.append(i * k);
            sumaTotal += i * k;
            i++;
        }

        String nombrePC = obtenerNombrePC();
        String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String etiquetaPC = "Computa" + "d" + "ora";

        String mensaje = String.format(
                "Serie: %s (%d terminos)%n"
                + "Suma total: %d%n"
                + etiquetaPC + ": %s | Fecha: %s",
                serie.toString(), n, sumaTotal, nombrePC, fechaHora);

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
