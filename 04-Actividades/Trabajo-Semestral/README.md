# Trabajo semestral — Sistema de Gestión de Transporte Público

## Descripción
Proyecto semestral de Programación 1 (Grupo 4). El sistema organiza la gestión básica de un transporte público: rutas, paradas, horarios, venta/validación de boletos y registro de incidencias. Define tres roles con permisos distintos: **Pasajero** (consulta y compra/recarga), **Conductor** (valida boletos y reporta incidencias) y **Administrador** (gestiona rutas, turnos y reportes).

## Integrantes del grupo
- Angel Diaz (8-1047-925)
- Erick de León (8-1041-2262)
- Carlos Barría (8-1025-1008)
- Jorge Pitti (8-976-1637)

**Facilitador:** Víctor Sarmiento  
**Materia:** Programación 1 — UTP, FISC, Licenciatura en Ciberseguridad (2026)

## Tecnologías / lenguaje
- Java (lógica de negocio y menús)
- Interfaz prevista: consola (Scanner) y JOptionPane
- Modelado: UML (diagrama de clases)

## Contenido de esta carpeta
- `src/` — código fuente Java del proyecto (paquetes `app`, `usuario`, `ruta`, `unidad`, `turno`, `boleto`, `incidencia`, `reporte`, `utils` y pruebas en `test`).
- `documentacion/` — documentación del proyecto (PDF de documentación completa y Avance 3 de diseño de interfaz/validaciones).
- `capturas/` — capturas de pantalla de la interfaz/consola y diálogos.
- `presentacion/` — presentación del sistema (PPTX/HTML).
- `uml-web/` — visualización web del UML (`index.html`, `assets/`).
- `README_repo.md` — README original del repositorio del proyecto.

## Cómo ejecutar
Desde la raíz del proyecto (carpeta `Trabajo-Semestral`):

```bash
# Compilar
javac -d out $(find src/main -name "*.java")

# Ejecutar
java -cp out app.Main
```

Para compilar/ejecutar pruebas (si aplica):
```bash
javac -d out $(find src -name "*.java")
java -cp out test.PruebasSistema
```

## Estructura funcional (resumen)
- **Modelo:** Usuario, Pasajero, Conductor, Administrador, Ruta, Parada, Horario, Unidad, Boleto, Incidencia, Reporte.
- **Operaciones clave:** inicio de sesión, consulta de rutas/horarios, compra y validación de boletos, registro de incidencias, generación de reportes.
- **Validaciones:** verificación de campos vacíos, formato de correo, contraseña, montos, IDs/códigos y manejo de excepciones sin cerrar la aplicación.
