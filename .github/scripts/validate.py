import os
import sys

errors = []


def check_dir(path):
    if not os.path.isdir(path):
        errors.append(f"Falta la carpeta: {path}")


def check_nonempty_file(path, min_bytes=1):
    if not os.path.isfile(path):
        errors.append(f"Falta el archivo: {path}")
    elif os.path.getsize(path) < min_bytes:
        errors.append(f"El archivo está vacío o es inválido (muy pequeño): {path}")


def check_folder_has_real_file(path):
    if not os.path.isdir(path):
        errors.append(f"Falta la carpeta: {path}")
        return
    files = [f for f in os.listdir(path) if f != ".gitkeep"]
    if not files:
        errors.append(f"La carpeta está vacía, falta tu evidencia: {path}")


# 1. Carpetas de primer nivel
top_folders = [
    "01-Portada",
    "02-Descripcion-del-Curso",
    "03-Presentacion-General-del-Estudiante",
    "04-Actividades",
    "05-Material-de-Clases",
    "06-Conclusion-Final",
]
for f in top_folders:
    check_dir(f)

# 2. Descripción del curso (deben subirlos los estudiantes, no vacíos)
check_nonempty_file("02-Descripcion-del-Curso/plan-de-contenido.pdf", min_bytes=10)
check_nonempty_file("02-Descripcion-del-Curso/planificacion-programa-semestral.pdf", min_bytes=10)

# 3. Portada / Presentación / Conclusión
check_nonempty_file("01-Portada/portada.md")
check_nonempty_file("03-Presentacion-General-del-Estudiante/presentacion.md")
check_nonempty_file("06-Conclusion-Final/conclusion.md")

# 4. Actividades
for i in range(1, 7):
    check_folder_has_real_file(f"04-Actividades/Talleres/taller-{i:02d}")
for i in range(1, 7):
    check_folder_has_real_file(f"04-Actividades/Laboratorios/laboratorio-{i:02d}")
for i in range(1, 3):
    check_folder_has_real_file(f"04-Actividades/Tareas/tarea-{i:02d}")
for i in range(1, 4):
    check_nonempty_file(f"04-Actividades/Parciales/parcial-{i:02d}/reflexion.md")
check_folder_has_real_file("04-Actividades/Trabajo-Semestral")

# 5. Material de clases - nombres EXACTOS (provistos por el profesor)
modulo1_files = [
    "Conectando la arquitectura UML.pdf",
    "MODULO1_Módulo I_v2.pdf",
    "MODULO1_orientacion-a-objetos.pdf",
    "MODULO1_Relaciones_UML_POO_2026.pdf",
]
modulo2_files = [
    "2026_UNIDAD_2.3_elementos-basicos-java.html",
    "2026_UNIDAD_2.4_clases-objetos-java.html",
    "2026_UNIDAD_2.5_metodos-java.html",
]
modulo3_files = [
    "Módulo3_Control_de_Errores.pdf",
    "UTP - Módulo III.pdf",
]

for fname in modulo1_files:
    check_nonempty_file(f"05-Material-de-Clases/Modulo-I/{fname}")
for fname in modulo2_files:
    check_nonempty_file(f"05-Material-de-Clases/Modulo-II/{fname}")
for fname in modulo3_files:
    check_nonempty_file(f"05-Material-de-Clases/Modulo-III/{fname}")

if errors:
    print("❌ El portafolio NO cumple con la estructura requerida:\n")
    for e in errors:
        print(f"  - {e}")
    print(f"\nTotal de problemas encontrados: {len(errors)}")
    sys.exit(1)
else:
    print("✅ ¡Felicidades! Tu portafolio cumple con toda la estructura requerida.")
    sys.exit(0)
