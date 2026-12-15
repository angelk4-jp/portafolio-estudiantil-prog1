# Documento de Diseño de Interfaz y Validaciones

## Avance 3 - Sistema de Gestión de Transporte Público

**Universidad Tecnológica de Panamá**  
Facultad de Ingeniería de Sistemas Computacionales  
Licenciatura en Ciberseguridad  
Semestral de Programación 1  

| Dato | Información |
| --- | --- |
| Grupo | #4 |
| Tema | Sistema de Gestión de Transporte Público |
| Materia | Programación |
| Integrantes | Ángel Díaz (8-1047-925), Erick de León (8-1041-2262), Carlos Barría (8-1025-1008), Jorge Pitti (8-976-1637) |
| Asesor académico | Víctor Sarmiento |
| Aula | 1S3212 |
| Entregable | Avance 3 - Diseño de interfaz, validaciones y actualización por retroalimentación |

---

## Índice

1. Introducción
2. Diseño de Interfaz de Usuario (UI/UX)
   2.1. Criterios de diseño
   2.2. Mapa de pantallas
   2.3. Prototipos de pantallas: consola y JOptionPane
   2.4. Flujo de navegación entre opciones
3. Validaciones por cada entrada de usuario
   3.1. Estrategia general de validación
   3.2. Catálogo de entradas y mensajes de error
   3.3. Manejo de excepciones
   3.4. Ejemplos de implementación
4. Actualización basada en retroalimentación
5. Entrega técnica
6. Conclusión
7. Anexo A. Evidencia gráfica de la interfaz web
8. Anexo B. Prototipos gráficos y diagrama de flujo
9. Anexo C. Diálogos JOptionPane de validación
10. Anexo D. Prototipos de consola por pantalla

---

## 1. Introducción

El proyecto Semestral de Programación 1 ha avanzado desde el modelado conceptual del dominio (Avance 1) hasta una estructura de paquetes en Java con clases, colecciones y pruebas básicas (Avance 2). En este tercer avance se formaliza **cómo el usuario interactúa con el sistema** y **cómo se valida cada dato que introduce**, dos aspectos que determinan la robustez y la usabilidad de la aplicación.

Se diseñan dos mecanismos de interacción sobre la misma lógica de negocio:

- **Consola**: lectura de datos con `Scanner` y menús numéricos impresos en pantalla.
- **JOptionPane**: ventanas modales (`showInputDialog`, `showOptionDialog`, `showMessageDialog`) para el mismo conjunto de operaciones.

Ambos modos comparten las reglas de validación, los rangos y los mensajes de error, de modo que el usuario reciba la misma respuesta sin importar la interfaz elegida. Este documento sirve además como referencia para la implementación de los formularios y como evidencia de las mejoras aplicadas a partir de las revisiones de los avances anteriores.

---

## 2. Diseño de Interfaz de Usuario (UI/UX)

### 2.1. Criterios de diseño

| Criterio | Aplicación en el sistema |
| --- | --- |
| Consistencia | Los mismos rótulos y mensajes aparecen en consola y en JOptionPane. La opción `0` siempre significa "volver" o "salir". |
| Claridad | Cada menú enumerate las acciones disponibles antes de pedir una entrada; se muestra el formato esperado junto al campo. |
| Retroalimentación inmediata | Toda operación termina con un mensaje de confirmación, de error o de advertencia, nunca con una pantalla vacía. |
| Recuperación ante errores | Un dato inválido no cierra la aplicación: se muestra el motivo y se solicita nuevamente. |
| Botón de escape | En JOptionPane, cancelar equivale a "volver al menú anterior"; en consola equivale a digitar `0`. |
| Seguridad | La contraseña nunca se muestra en pantalla y se almacena como SHA-256; los errores de login no revelan cuál campo falló. |

### 2.2. Mapa de pantallas

| ID | Pantalla | Versión consola | Versión JOptionPane | Rol |
| --- | --- | --- | --- | --- |
| P-01 | Menú principal y selección de interfaz | Menú numérico | `showOptionDialog` | Todos |
| P-02 | Inicio de sesión | Solicitud de correo y contraseña | `showInputDialog` / `JPasswordField` | Todos |
| P-03 | Menú del pasajero | Menú numérico | `showOptionDialog` | Pasajero |
| P-04 | Compra de boleto | Listado de horarios + confirmación | Diálogo con lista desplegable | Pasajero |
| P-05 | Recarga de saldo | Entrada de monto | `showInputDialog` con formato | Pasajero |
| P-06 | Menú del conductor | Menú numérico | `showOptionDialog` | Conductor |
| P-07 | Validación de boleto y registro de incidencia | Código + tipo + descripción | Diálogos secuenciales | Conductor |
| P-08 | Menú del administrador | Menú numérico | `showOptionDialog` | Administrador |
| P-09 | Creación de turnos y reportes | Formulario por pasos | Diálogo con campos | Administrador |
| P-10 | Mensajes del sistema | Impresión con prefijo `[ERROR]` / `[OK]` | `showMessageDialog` | Todos |

### 2.3. Prototipos de pantallas

#### P-01. Menú principal - versión consola

```
============================================================
  SISTEMA DE GESTION DE TRANSPORTE PUBLICO
  Grupo 4 - Semestral de Programacion 1
============================================================
  Seleccione el modo de interfaz:
    [C] Consola    [J] JOptionPane

  Modo: C
------------------------------------------------------------
  MENU PRINCIPAL
    1. Iniciar sesion
    2. Consultar rutas y horarios (invitado)
    3. Ayuda
    0. Salir
------------------------------------------------------------
  Opcion: _
```

#### P-01b. Menú principal - versión JOptionPane

```
+------------------------------------------------------------+
|  SISTEMA DE GESTION DE TRANSPORTE PUBLICO            [X]    |
+------------------------------------------------------------+
|  Bienvenido. Seleccione una opcion:                         |
|                                                            |
|  [ 1 ] Iniciar sesion                                       |
|  [ 2 ] Consultar rutas y horarios (invitado)                |
|  [ 3 ] Ayuda                                                |
|  [ 0 ] Salir                                                |
|                                                            |
|              [ Aceptar ]        [ Salir ]                   |
+------------------------------------------------------------+
```

Equivalencia técnica: `JOptionPane.showOptionDialog(null, mensaje, titulo,
JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones,
opciones[0])`. El valor devuelto se convierte en la misma variable `opcion`
que se usa en consola.

#### P-02. Inicio de sesión - versión consola

```
------------------------------------------------------------
  INICIO DE SESION
  Formato de correo: usuario@dominio.com
------------------------------------------------------------
  Correo electronico : ana@utp.ac.pa
  Contrasena         : ********
------------------------------------------------------------
  [OK] Sesion iniciada. Rol: CONDUCTOR
  Presione Enter para continuar...
```

#### P-02b. Inicio de sesión - versión JOptionPane

```
+------------------------------------------------------------+
|  INICIO DE SESION                                    [X]    |
+------------------------------------------------------------+
|  Correo electronico : [ ana@utp.ac.pa            ]          |
|  Contrasena         : [ ********                 ]          |
|                                                            |
|  El campo contrasena usa JPasswordField (oculto).           |
|                                                            |
|            [ Ingresar ]        [ Cancelar ]                |
+------------------------------------------------------------+
```

Si las credenciales son incorrectas se muestra el diálogo de error:

```
+------------------------------------------+
|  ERROR DE ACCESO                   [X]   |
+------------------------------------------+
|  Correo o contrasena incorrectos.        |
|  Verifique los datos e intente de nuevo. |
|                 [ Aceptar ]              |
+------------------------------------------+
```

#### P-03. Menú del pasajero

```
------------------------------------------------------------
  MENU PASAJERO - Ana Torres
  Saldo disponible: B/. 25.00
------------------------------------------------------------
  1. Consultar rutas y horarios
  2. Comprar boleto
  3. Recargar saldo
  4. Consultar mis boletos
  0. Volver al menu principal
------------------------------------------------------------
  Opcion: _
```

En JOptionPane el mismo menú se presenta con `showOptionDialog` y un panel
que muestra el saldo en la parte superior. La opción "Cancelar" ejecuta la
misma acción que la opción `0`.

#### P-04. Compra de boleto

```
------------------------------------------------------------
  COMPRAR BOLETO
------------------------------------------------------------
  Ruta 1 - Via Espana (Tocumen -> San Miguelito)   B/. 0.35

  Horarios disponibles:
    [1] 06:00 - 07:00   LUN,MAR,MIE,JUE,VIE
    [2] 08:30 - 09:30   LUN,MAR,MIE,JUE,VIE
    [3] 12:00 - 13:00   SAB,DOM

  Seleccione horario (0 para volver): 2
  Saldo actual: B/. 25.00   |   Costo: B/. 0.35
  Confirme la compra [S/N]: S
------------------------------------------------------------
  [OK] Boleto generado. Codigo: 3f8a...   Saldo: B/. 24.65
------------------------------------------------------------
```

En JOptionPane se sustituye la lista numérica por un `JComboBox` con los
horarios y la confirmación por `showConfirmDialog` con botones Sí/No.

#### P-06 y P-07. Menú del conductor y registro de incidencia

```
------------------------------------------------------------
  MENU CONDUCTOR - Carlos Ruiz
------------------------------------------------------------
  1. Consultar mis turnos
  2. Validar boleto
  3. Registrar incidencia
  0. Volver al menu principal
------------------------------------------------------------
  Opcion: 3
------------------------------------------------------------
  REGISTRO DE INCIDENCIA
  Tipo [MECANICA/ACCIDENTE/RETRASO/OTRO]: MECANICA
  Unidad (ID): 7
  Descripcion (10 a 300 caracteres): Falla de frenos en parada 4
------------------------------------------------------------
  [OK] Incidencia #12 registrada. Estado: ABIERTA
------------------------------------------------------------
```

#### P-08 y P-09. Creación de turno - versión consola

```
------------------------------------------------------------
  CREAR TURNO (ADMINISTRADOR)
------------------------------------------------------------
  Fecha (AAAA-MM-DD)      : 2026-12-02
  Hora inicio (HH:mm)     : 06:00
  Hora fin (HH:mm)        : 14:00
  ID de ruta              : 1
  ID de conductor         : 4
  ID de unidad            : 7
------------------------------------------------------------
  [OK] Turno #21 creado. Duracion: 8.0 horas
------------------------------------------------------------
```

En JOptionPane se emplea un panel `JPanel` con `GridLayout` y `JFormattedTextField`
para fecha y hora; el botón Aceptar ejecuta las mismas validaciones descritas
en la sección 3.

### 2.4. Flujo de navegación entre opciones

Diagrama en notación Mermaid (puede pegarse directamente en GitHub, Notion o
el propio documento):

```mermaid
flowchart TD
    A[Inicio] --> B{Selecciona modo de interfaz}
    B -->|Consola| C[Menu principal consola]
    B -->|JOptionPane| D[Menu principal dialogo]
    C --> E{Iniciar sesion}
    D --> E
    E -->|Si| F[Leer correo y contrasena]
    F --> G{Formato y credenciales validos}
    G -->|No| H[Mostrar mensaje personalizado]
    H --> F
    G -->|Si| I{Rol del usuario}
    E -->|No, consultar rutas| J[Catalogo de rutas y horarios]
    I -->|Pasajero| K[Menu pasajero]
    I -->|Conductor| L[Menu conductor]
    I -->|Administrador| M[Menu administrador]
    K --> N[Comprar boleto, recargar saldo, consultar boletos]
    L --> O[Validar boleto, registrar incidencia, consultar turnos]
    M --> P[Registrar ruta, asignar unidad, crear turno, generar reporte]
    N --> Q{Desea otra operacion}
    O --> Q
    P --> Q
    J --> Q
    Q -->|Si| E
    Q -->|No| R[Cerrar sesion y fin]
```

Representación textual del mismo flujo:

```
   [Inicio]
      |
      v
 [Elegir interfaz: Consola / JOptionPane]
      |
      v
 [Menu principal] ---> [Consultar rutas (invitado)] ---+
      |                                                |
      v                                                |
 [Iniciar sesion] --datos invalidos--> [Error + reintento]
      |
      v
 [Validar formato y credenciales] --fallo--> [Mensaje] --+
      | ok                                              |
      v                                                 |
 [Identificar rol]                                      |
   |        |          |                                |
   v        v          v                                |
Pasajero Conductor Administrador                        |
   |        |          |                                |
   v        v          v                                |
[Operaciones del rol] ---------------------------------+
      |
      v
 [Desea otra operacion?] --Si--> [Menu principal]
      |
      No
      v
 [Cerrar sesion / Fin]
```

---

## 3. Validaciones por cada entrada de usuario

### 3.1. Estrategia general de validación

Toda entrada de datos sigue el mismo ciclo:

1. **Leer** el valor crudo (`Scanner.nextLine()` o `JOptionPane.showInputDialog()`).
2. **Normalizar**: recortar espacios con `trim()` y, cuando aplique, convertir a mayúsculas.
3. **Comprobar nulidad**: un diálogo cancelado devuelve `null` y debe tratarse como "volver", no como error de formato.
4. **Validar formato, tipo y rango** en la clase `utils.Validador` (actualmente contiene `correoValido` y `textoNoVacio`; el resto se propone como ampliación).
5. **Convertir** al tipo de destino (`int`, `double`, `LocalDate`, `LocalTime`) dentro de un bloque `try/catch`.
6. **Informar** con un mensaje personalizado e **invitar a corregir** sin salir de la pantalla. Los diálogos JOptionPane utilizados para estos mensajes se muestran en el **Anexo C**.

Los mensajes de error incluyen siempre tres partes: **qué falló**, **formato esperado** y **cómo corregirlo**. Ejemplo: `"Monto inválido. Debe ser un número mayor que 0 y menor o igual que 10000.00. Ejemplo: 5.50"`.

### 3.2. Catálogo de entradas y mensajes de error

| ID | Entrada | Tipo esperado | Rango o formato válido | Mensaje de error personalizado |
| --- | --- | --- | --- | --- |
| E-01 | Opción de menú | `int` | 0 a 4, según el menú | "Opción inválida. Digite un número del 0 al 4." |
| E-02 | Modo de interfaz | `String` | `C` o `J` (mayúscula/minúscula) | "Modo no reconocido. Escriba C para consola o J para JOptionPane." |
| E-03 | Correo electrónico | `String` | `usuario@dominio.ext`, máx. 80 caracteres | "Correo electrónico inválido. Use el formato nombre@utp.ac.pa." |
| E-04 | Contraseña | `String` | 8 a 20 caracteres, una mayúscula, una minúscula y un dígito | "Contraseña inválida. Debe tener de 8 a 20 caracteres e incluir mayúscula, minúscula y número." |
| E-05 | Nombre completo | `String` | 2 a 50 caracteres, letras, tildes y espacios | "Nombre inválido. Use de 2 a 50 caracteres y solo letras o espacios." |
| E-06 | Cédula | `String` | 8 dígitos numéricos | "Cédula inválida. Debe contener exactamente 8 dígitos." |
| E-07 | Teléfono | `String` | 8 dígitos numéricos | "Teléfono inválido. Debe contener exactamente 8 dígitos, sin guiones." |
| E-08 | Monto de recarga o tarifa | `double` | > 0 y <= 10000.00, máx. 2 decimales | "Monto inválido. Debe ser mayor que 0 y menor o igual que 10000.00. Ejemplo: 5.50." |
| E-09 | ID de ruta, horario, unidad, conductor o turno | `int` | Entero positivo y existente en el catálogo | "ID inválido. Debe ser un entero positivo y corresponder a un registro existente." |
| E-10 | Código de boleto | `String` | 8 a 36 caracteres alfanuméricos o UUID | "Código de boleto inválido. Verifique el código impreso en el comprobante." |
| E-11 | Fecha de turno o reporte | `LocalDate` | `AAAA-MM-DD`, no anterior a la fecha actual | "Fecha inválida. Use el formato AAAA-MM-DD y no indique una fecha pasada." |
| E-12 | Hora de salida, llegada, inicio o fin | `LocalTime` | `HH:mm` en formato 24 horas; inicio < fin | "Hora inválida. Use HH:mm (00:00 a 23:59) y asegúrese de que la hora de inicio sea menor que la de fin." |
| E-13 | Días de operación | `String` | Lista de LUN, MAR, MIE, JUE, VIE, SAB, DOM separada por comas, sin repetidos | "Días inválidos. Use LUN,MAR,MIE,JUE,VIE,SAB,DOM sin repetir ningún día." |
| E-14 | Capacidad de unidad | `int` | 1 a 120 | "Capacidad inválida. Debe estar entre 1 y 120 pasajeros." |
| E-15 | Placa de unidad | `String` | 2 o 3 letras, guion y 4 dígitos (ej. PB-1234) | "Placa inválida. Use el formato XX-0000 o XXX-0000, por ejemplo PB-1234." |
| E-16 | Tipo de incidencia | `String` | `MECANICA`, `ACCIDENTE`, `RETRASO` u `OTRO` | "Tipo de incidencia no reconocido. Elija MECANICA, ACCIDENTE, RETRASO u OTRO." |
| E-17 | Descripción de incidencia | `String` | 10 a 300 caracteres | "Descripción inválida. Escriba entre 10 y 300 caracteres que expliquen la incidencia." |
| E-18 | Tipo de reporte | `String` | `RUTA`, `UNIDAD`, `FINANCIERO` u `OPERATIVO` | "Tipo de reporte no reconocido. Elija RUTA, UNIDAD, FINANCIERO u OPERATIVO." |
| E-19 | Confirmación Sí/No | `String` | Sí o No | "Confirmación inválida. Responda S para sí o N para no." |
| E-20 | Buscar ruta por nombre | `String` | 2 a 50 caracteres; si no hay resultados, avisar | "Búsqueda inválida. Escriba al menos 2 caracteres del nombre de la ruta." |

### 3.3. Manejo de excepciones

| ID | Excepción posible | Causa típica | Manejo y acción de recuperación |
| --- | --- | --- | --- |
| E-01, E-09, E-14 | `InputMismatchException` / `NumberFormatException` | El usuario escribe texto donde se espera un entero | Capturar, mostrar el mensaje E-01 o E-09, limpiar el buffer con `scanner.nextLine()` y volver a pedir el dato. |
| E-08 | `NumberFormatException` | Monto con letras, coma decimal o vacío | Capturar, rechazar el valor, pedirlo de nuevo con el ejemplo `5.50`. |
| E-08 | `IllegalArgumentException` | Monto negativo, cero o fuera de rango | Lanzar desde el validador con mensaje personalizado y capturar en la interfaz. |
| E-11 | `DateTimeParseException` | Fecha con formato distinto o inexistente (ej. 2026-02-30) | Capturar, mostrar el formato `AAAA-MM-DD` y repetir la entrada. |
| E-12 | `DateTimeParseException` | Hora fuera de `HH:mm` o mayor que 23:59 | Capturar, mostrar el formato correcto y repetir. |
| E-02 a E-20 | `NullPointerException` | El usuario pulsa Cancelar en un `JOptionPane` | Comprobar `valor == null` antes de validar y regresar al menú anterior. |
| E-09 | `NoSuchElementException` | El ID digitado no existe en la colección | Buscar primero en la lista; si no aparece, mostrar "No existe un registro con ese ID" y volver. |
| E-04 | Seguridad | Contraseña almacenada en texto plano | Aplicar `encriptarContrasena` (SHA-256) antes de guardar y comparar; nunca imprimir el valor real. |

> Nota: la excepción se captura **en la capa de interfaz**, mientras que las reglas de negocio y de formato viven en `utils.Validador`. Así se evita duplicar `try/catch` en cada pantalla y se mantiene un único mensaje por error.

### 3.4. Ejemplos de implementación

Lectura segura de una opción en consola:

```java
int opcion = -1;
try {
    opcion = Integer.parseInt(scanner.nextLine().trim());
    if (opcion < 0 || opcion > 4) {
        throw new IllegalArgumentException("Fuera de rango");
    }
} catch (NumberFormatException e) {
    System.out.println("Error: Opción inválida. Digite un número del 0 al 4.");
} catch (IllegalArgumentException e) {
    System.out.println("Error: Opción inválida. Digite un número del 0 al 4.");
}
```

Lectura segura de un monto con JOptionPane:

```java
String entrada = JOptionPane.showInputDialog(null, "Monto a recargar (0.01 - 10000.00):");
if (entrada == null) {
    return; // Cancelar = volver al menú
}
try {
    double monto = Double.parseDouble(entrada.trim().replace(',', '.'));
    if (monto <= 0 || monto > 10000.00) {
        throw new IllegalArgumentException("Monto fuera de rango");
    }
    pasajero.recargarSaldo(monto);
    JOptionPane.showMessageDialog(null, "Recarga exitosa. Nuevo saldo: B/. " + monto);
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(null,
        "Monto inválido. Debe ser un número mayor que 0 y menor o igual que 10000.00. Ejemplo: 5.50",
        "Error de entrada", JOptionPane.ERROR_MESSAGE);
} catch (IllegalArgumentException e) {
    JOptionPane.showMessageDialog(null,
        "Monto inválido. Debe ser mayor que 0 y menor o igual que 10000.00.",
        "Error de entrada", JOptionPane.ERROR_MESSAGE);
}
```

Validación de fecha con `LocalDate`:

```java
try {
    LocalDate fecha = LocalDate.parse(texto.trim());
    if (fecha.isBefore(LocalDate.now())) {
        throw new IllegalArgumentException("Fecha pasada");
    }
} catch (DateTimeParseException e) {
    mostrarError("Fecha inválida. Use el formato AAAA-MM-DD.");
} catch (IllegalArgumentException e) {
    mostrarError("Fecha inválida. No se permiten fechas anteriores a hoy.");
}
```

---

## 4. Actualización basada en retroalimentación

No se dispone de una transcripción literal de los comentarios del docente para los avances 1 y 2. Por ello, este apartado documenta las mejoras a partir de dos fuentes verificables: (a) las correcciones registradas por el equipo en el README y en el diagrama UML, y (b) la comparación directa entre el contenido del Avance 1 y del Avance 2 en el documento compartido por el grupo:
https://docs.google.com/document/d/1vQYEd7C_6u92JNDcd0lBSzouTShJZ1rJXPud7FCC6zQ/edit?usp=sharing
Si el docente entrega comentarios adicionales, se incorporarán en la versión final del documento.

| # | Observación o comentario registrado | Avance | Mejora implementada | Evidencia en el repositorio |
| --- | --- | --- | --- | --- |
| 1 | Faltaba la relación entre `Turno` y `Ruta` | 1 | Se agregó la asociación `Ruta 1 -- 0..* Turno : programado en` | ``diagrama-clases.puml` (`docs/uml`)`, línea 182; `README.md`, "Correcciones aplicadas al diagrama", punto 1 |
| 2 | Multiplicidades incorrectas en `Turno-Unidad`, `Conductor-Turno`, `Ruta-Unidad` y `Reporte` | 1 | Se ajustaron a `1 -- 0..*`, `1 -- 0..*` y `0..* -- 0..1` según corresponda | ``diagrama-clases.puml` (`docs/uml`)`, líneas 179 a 190; `README.md`, punto 2 |
| 3 | No aparecían las claves foráneas en el modelo | 1 | Se incluyeron `idHorario`, `idPasajero`, `idRuta`, `idUnidad` e `idConductor` | `Boleto.java` (líneas 13-14), `Horario.java` (línea 12), `Parada.java` (línea 9), `Unidad.java` (línea 12), `Incidencia.java` (líneas 12-13), `Turno.java` (líneas 13-15) |
| 4 | Nomenclatura inconsistente de `contrasena` y `encriptarContrasena`, y tipos `boolean` mal escritos | 1 | Se unificó el nombre del campo y del método, y se usó `boolean` como tipo primitivo | `Usuario.java` (líneas 8 y 28), `Ruta.java` (línea 13), `Conductor.java` (línea 13), `README.md`, punto 4 |
| 5 | `mostrarMenu()` no estaba declarado como abstracto | 1 | Se marcó `{abstract}` en `Usuario` y se implementó en las tres subclases | ``diagrama-clases.puml` (`docs/uml`)`, línea 16; `Usuario.java`, línea 26; `Pasajero.java`, `Conductor.java`, `Administrador.java` |
| 6 | `Incidencia` estaba asociada a `Ruta` en lugar de `Unidad` | 1 | Se corrigió a `Incidencia 0..* -- 1 Unidad : ocurre en` | ``diagrama-clases.puml` (`docs/uml`)`, línea 177; `Incidencia.java`, línea 12; `README.md`, punto 6 |
| 7 | Conveniencia de organizar el código por dominio y no en una sola carpeta | 2 | Se crearon los paquetes `usuario`, `ruta`, `boleto`, `turno`, `unidad`, `incidencia`, `reporte` y `utils` | Estructura de `src/main` en el repositorio; `README.md`, sección "Estructura del proyecto" |
| 8 | Necesidad de centralizar validaciones y usar colecciones | 2 | Se creó `utils.Validador` con `correoValido` y `textoNoVacio`; `Ruta` usa `ArrayList` para paradas y horarios | `Validador.java` (líneas 8-14); `Ruta.java` (líneas 14-15 y 26-34); `PruebasSistema.java` |
| 9 | El documento de avance 2 repetía el código de `Main` bajo el título de conexión | 2 | El repositorio mantiene un único punto de entrada, `app.Main`, y las pruebas se ejecutan de forma independiente | `Main.java` (`src/main/app`); `PruebasSistema.java` (`src/test`); `README.md`, sección "Compilar y ejecutar" |
| 10 | Se requiere hoy una interfaz con retroalimentación y validación de entradas | 2 | Se amplía el diseño con prototipos en consola y JOptionPane y el catálogo de 20 entradas validadas | Secciones 2 y 3 de este documento |

Como complemento, la siguiente tabla compara directamente el contenido del Avance 1 y del Avance 2 en el enlace indicado, lo que constituye evidencia concreta de la actualización del proyecto:

| Sección del documento | Avance 1 | Mejora registrada en el Avance 2 | Evidencia |
| --- | --- | --- | --- |
| Tabla 1 - Asignación de rutas | Paradas con horarios estipulados | Paradas **en orden** y horarios de operación | Documento compartido, "Tabla 1 ... avance #2" |
| Tabla 1 - Venta de boletos | Compra de boleto para un horario | Compra **descontando saldo digital** en un horario específico | Documento compartido, "Tabla 1 ... avance #2" |
| Tabla 1 - Reportes | Reportes operativos y estadísticos | Reportes operativos y **financieros**: ingresos, turnos, boletos y estado de unidades | Documento compartido, "Tabla 1 ... avance #2" |
| Tabla 1 - Acceso por rol | Herencia para inicio y cierre de sesión | Herencia más **sesiones HTTP** y **SHA-256** según el rol | Documento compartido, "Tabla 1 ... avance #2" |
| Tabla 2 - Clases y métodos | Conjunto inicial de atributos y métodos | Nuevos métodos: `reembolsar`, `estaCompleta`, `estaFinalizado` y `agregarDato` | Documento compartido, "Tabla 2 ... avance #2" |
| Diagrama de clases | Un enlace al diagrama inicial | Dos enlaces al diagrama actualizado | Documento compartido, "Diagrama de clases actualizada" |
| Estructura del proyecto | Estructura de carpetas inicial | Estructura ampliada con soporte a Java, base de datos e interfaz web | Documento compartido, "Estructura del proyecto actualizada" |

Las mejoras de este avance son **de diseño**: las reglas de validación quedan especificadas para implementarse en `Validador` y en las capas de interfaz, manteniendo la compatibilidad con las clases existentes del repositorio.

---

## 5. Entrega técnica

| Entregable | Ubicación | Resp. | Estado |
| --- | --- | --- | --- |
| Documento PDF de diseño e interfaces | `docs/Documento-Diseno-Interfaz-y-Validaciones-Avance3.pdf` en el repositorio de GitHub | Equipo | Por subir |
| Mismo PDF adjunto a la tarea | Tarea del Avance 3 en Microsoft Teams | Equipo | Por adjuntar |
| ZIP con todos los archivos `.java` | Adjunto a la tarea de Teams (`Avance3.java.zip`) | Equipo | Por comprimir y subir |
| Diagrama de flujo y prototipos | Dentro del PDF, secciones 2.3 y 2.4 | Doc. | Incluido |
| Retroalimentación y evidencia | Dentro del PDF, sección 4 | Doc. | Incluido |

Contenido del ZIP de código fuente (14 archivos):

```
src/main/app/Main.java
src/main/usuario/Usuario.java
src/main/usuario/Pasajero.java
src/main/usuario/Conductor.java
src/main/usuario/Administrador.java
src/main/ruta/Ruta.java
src/main/ruta/Parada.java
src/main/ruta/Horario.java
src/main/boleto/Boleto.java
src/main/turno/Turno.java
src/main/unidad/Unidad.java
src/main/incidencia/Incidencia.java
src/main/reporte/Reporte.java
src/main/utils/Validador.java
```

> Recordatorio de la tarea: la entrega se realiza **un día antes de la presentación**, forma parte del **25 % de la nota semestral** (promediada con los avances 1 y 2) y debe subirse tanto al repositorio como a Teams.

---

## 6. Conclusión

El diseño presentado unifica dos formas de interacción -consola y JOptionPane- sobre un mismo conjunto de reglas de negocio, lo que reduce la duplicación de código y garantiza mensajes coherentes para el usuario. La especificación de las veinte entradas, sus rangos, sus mensajes personalizados y el manejo de excepciones cubre los puntos donde el sistema es más vulnerable a datos incorrectos: menús, credenciales, montos, fechas, horas e identificadores.

Finalmente, el apartado de retroalimentación documenta diez mejoras con evidencia verificable en el repositorio, desde la corrección de multiplicidades en el UML hasta la centralización de validaciones en `Validador`. Con este avance el proyecto pasa de un modelo estático a una propuesta de interfaz completa, lista para ser implementada y evaluada en la presentación.

---

## Anexo A. Evidencia gráfica de la interfaz web

Las siguientes capturas fueron enviadas por el equipo y muestran la interfaz web implementada. Complementan la sección 2 como evidencia de los flujos por rol y de los campos sujetos a validación. **No sustituyen** los prototipos obligatorios de consola y JOptionPane, que se presentan en el Anexo B.

![Inicio de sesión en la interfaz web](capturas/captura-1-login.jpeg)
**Captura A1.** Inicio de sesión: acceso por correo y contraseña según el rol.

![Panel del conductor con el turno del día](capturas/captura-2-panel-conductor.jpeg)
**Captura A2.** Panel del conductor: turno asignado, unidad, ruta y horario.

![Validación de boleto por código](capturas/captura-3-validar-boleto.jpeg)
**Captura A3.** Validación de boleto: el conductor introduce el código del pasajero.

![Registro de incidencias del conductor](capturas/captura-4-incidencias.jpeg)
**Captura A4.** Registro de incidencias vinculadas a la unidad del turno.

![Compra de boleto del pasajero](capturas/captura-5-comprar-boleto.jpeg)
**Captura A5.** Compra de boleto: rutas, horarios del día, tarifa y saldo disponible.

![Administración de rutas](capturas/captura-6-admin-rutas.jpeg)
**Captura A6.** Administración de rutas, paradas, horarios y estados.

---

## Anexo B. Prototipos gráficos y diagrama de flujo

Estas figuras son los esquemas dibujados que cumplen el requisito de utilizar **consola y JOptionPane** en los prototipos, además del diagrama de flujo de navegación solicitado en el punto 1.

![Prototipo de menú principal en consola](figuras/01-consola-menu-principal.png)
**Figura B1.** Menú principal en consola: selección de interfaz y opciones del rol.

![Prototipo de menú principal con JOptionPane](figuras/09-joptionpane-menu.png)
**Figura B2.** Menú principal con JOptionPane: `showOptionDialog` con las mismas opciones.

![Prototipo de compra de boleto en consola](figuras/06-consola-compra-boleto.png)
**Figura B3.** Compra de boleto en consola: horarios, confirmación y saldo resultante.

![Prototipo de login con JOptionPane](figuras/10-joptionpane-login.png)
**Figura B4.** Inicio de sesión con JOptionPane y campo de contraseña oculto.

![Mensaje de error personalizado con JOptionPane](figuras/11-joptionpane-error.png)
**Figura B5.** Mensaje de error personalizado devuelto por `showMessageDialog`.

![Diagrama de flujo de navegación](figuras/12-diagrama-flujo.png)
**Figura B6.** Diagrama de flujo de navegación entre opciones, roles y recuperación ante errores.

---

## Anexo C. Diálogos JOptionPane de validación

Los siguientes diálogos muestran cómo el sistema comunica al usuario cada validación descrita en la sección 3. Todos usan `JOptionPane.showMessageDialog` o `showConfirmDialog`, con el mismo mensaje que se imprime en consola.

![Diálogo de opción inválida](figuras/13-dialogo-opcion.png)
**Diálogo C1.** Opción de menú fuera de rango: se captura la excepción y se solicita nuevamente.

![Diálogo de credenciales incorrectas](figuras/14-dialogo-credenciales.png)
**Diálogo C2.** Credenciales incorrectas: el mensaje no revela cuál campo falló.

![Diálogo de monto inválido](figuras/15-dialogo-monto.png)
**Diálogo C3.** Monto inválido: se indica el rango y se da un ejemplo de formato.

![Diálogo de ID inexistente](figuras/16-dialogo-id.png)
**Diálogo C4.** ID no encontrado en el catálogo: se pide verificar el número.

![Diálogo de fecha inválida](figuras/17-dialogo-fecha.png)
**Diálogo C5.** Fecha con formato incorrecto o anterior a hoy.

![Diálogo de incidencia inválida](figuras/18-dialogo-incidencia.png)
**Diálogo C6.** Descripción de incidencia fuera del rango de caracteres permitido.

![Diálogo de confirmación de compra](figuras/19-dialogo-confirmacion.png)
**Diálogo C7.** Confirmación de compra con botones Sí/No mediante `showConfirmDialog`.

![Diálogo de operación exitosa](figuras/20-dialogo-exito.png)
**Diálogo C8.** Confirmación de incidencia registrada correctamente.

---

## Anexo D. Prototipos de consola por pantalla

Estas pantallas de consola corresponden una a una con las seis capturas descritas en la sección de diseño de interfaz. Usan los mismos datos, los mismos mensajes de error y las mismas reglas de validación que las versiones web y JOptionPane. Las figuras B1 y B3 del Anexo B fueron corregidas para mantener esta correspondencia.

![Inicio de sesión en consola](figuras/02-consola-login.png)
**Figura D1.** Inicio de sesión: correo, contraseña oculta y mensaje de credenciales incorrectas.

![Panel del conductor en consola](figuras/03-consola-panel-conductor.png)
**Figura D2.** Panel del conductor: turno, unidad, ruta y horario asignados.

![Validación de boleto en consola](figuras/04-consola-validar-boleto.png)
**Figura D3.** Validación de boleto: el conductor introduce el código del pasajero y ve el resultado.

![Registro de incidencias en consola](figuras/05-consola-incidencias.png)
**Figura D4.** Registro de incidencias: tipo, descripción y unidad vinculada al turno.

![Administración de rutas en consola](figuras/07-consola-admin-rutas.png)
**Figura D5.** Administración de rutas: tabla de rutas y opciones de paradas, horarios y estados.

![Mensajes de validación en consola](figuras/08-consola-validaciones.png)
**Figura D6.** Mensajes de error en consola: opción, monto, ID y fecha, iguales a los de JOptionPane.
