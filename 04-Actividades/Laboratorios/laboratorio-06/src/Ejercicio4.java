import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.awt.GraphicsEnvironment;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Laboratorio 6 - Ejercicio 4
 * Validador de Contrasena con do-while
 *
 * Autor: Angel Diaz
 */
public class Ejercicio4 {

    static final BufferedReader ENTRADA =
            new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        int intentos = 0;
        boolean valida = false;

        do {
            String contrasena = leerTexto("Ingrese la contrasena:");
            intentos++;
            if (contrasena == null) {
                contrasena = "";
            }

            if (contrasena.length() < 8) {
                mostrar("La contrasena debe tener al menos 8 caracteres");
                continue;
            }

            boolean tieneDigito = false;
            boolean tieneMayuscula = false;
            for (int i = 0; i < contrasena.length(); i++) {
                char c = contrasena.charAt(i);
                if (Character.isDigit(c)) {
                    tieneDigito = true;
                }
                if (Character.isUpperCase(c)) {
                    tieneMayuscula = true;
                }
            }

            if (!tieneDigito) {
                mostrar("La contrasena debe tener al menos un digito");
            } else if (!tieneMayuscula) {
                mostrar("La contrasena debe tener al menos una mayuscula");
            } else {
                valida = true;
            }
        } while (!valida);

        String nombrePC = obtenerNombrePC();
        String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String mensaje = String.format(
                "Contrasena aceptada%n"
                + "Intentos realizados: %d%n"
                + "Computadora: %s | Fecha: %s",
                intentos, nombrePC, fechaHora);

        mostrar(mensaje);
    }

    static String leerTexto(String mensaje) throws Exception {
        if (GraphicsEnvironment.isHeadless()) {
            return ENTRADA.readLine();
        }
        return JOptionPane.showInputDialog(null, mensaje);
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
