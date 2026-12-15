import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.awt.GraphicsEnvironment;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Laboratorio 6 - Ejercicio 2
 * Calculadora de Descuentos con switch
 *
 * Autor: Angel Diaz
 */
public class Ejercicio2 {

    static final BufferedReader ENTRADA =
            new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        int semilla = leerSemilla();

        double precio = 10.0 + (semilla % 90) + (semilla % 11) * 0.5;
        int codigo = (semilla % 5) + 1;

        int descuentoPct;
        switch (codigo) {
            case 1:
                descuentoPct = 10;
                break;
            case 2:
                descuentoPct = 15;
                break;
            case 3:
                descuentoPct = 5;
                break;
            case 4:
                descuentoPct = 20;
                break;
            default:
                descuentoPct = 0;
                break;
        }

        double descuentoMonto = precio * (descuentoPct / 100.0);
        double precioFinal = precio - descuentoMonto;

        String nombrePC = obtenerNombrePC();
        String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String mensaje = String.format(
                "Precio original : $ %.2f%n"
                + "Descuento (%d%%) : $ %.2f%n"
                + "Precio final    : $ %.2f%n"
                + "Computadora: %s | Fecha: %s",
                precio, descuentoPct, descuentoMonto, precioFinal,
                nombrePC, fechaHora);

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
