import javax.swing.*;

public class SistemaAcademicoGUI {

    public static void main(String[] args) {

        while (true) {

            String opcion = JOptionPane.showInputDialog(
                    "=== Sistema Académico ===\n"
                            + "1. Agregar Estudiante\n"
                            + "2. Registrar Calificación\n"
                            + "3. Ver Promedio\n"
                            + "4. Salir\n"
                            + "Seleccione una opción:"
            );

            if (opcion == null) return;

            switch (opcion) {

                case "1" -> agregarEstudianteGUI();

                case "2" -> registrarCalificacionGUI();

                case "3" -> verPromedioGUI();

                case "4" -> {
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    return;
                }

                default -> JOptionPane.showMessageDialog(
                        null,
                        "Opción inválida",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private static void agregarEstudianteGUI() {

        String nombre = JOptionPane.showInputDialog("Nombre del estudiante:");
        if (nombre == null) return;

        String id = JOptionPane.showInputDialog("ID del estudiante:");
        if (id == null) return;

        try {
            SistemaAcademico.agregarEstudiante(nombre, id);
            JOptionPane.showMessageDialog(null, "Estudiante agregado con éxito");

        } catch (DatoVacioException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void registrarCalificacionGUI() {

        String dato = JOptionPane.showInputDialog("Nombre o ID del estudiante:");
        if (dato == null) return;

        Estudiante estudiante = SistemaAcademico.buscarEstudiante(dato);

        if (estudiante == null) {
            JOptionPane.showMessageDialog(null,
                    "Estudiante NO encontrado",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double nota = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese la calificación:")
            );

            SistemaAcademico.agregarCalificacionPorId(estudiante.getId(), nota);

            JOptionPane.showMessageDialog(null, "Calificación registrada");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un número válido");

        } catch (CalificacionFueraDeRangoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(),
                    "Calificación inválida", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void verPromedioGUI() {

        String dato = JOptionPane.showInputDialog("Nombre o ID del estudiante:");
        if (dato == null) return;

        Estudiante estudiante = SistemaAcademico.buscarEstudiante(dato);

        if (estudiante == null) {
            JOptionPane.showMessageDialog(null,
                    "Estudiante NO encontrado",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double promedio = SistemaAcademico.calcularPromedio(estudiante.getId());

        if (promedio == -1) {
            JOptionPane.showMessageDialog(null, "El estudiante no tiene calificaciones");
        } else {
            JOptionPane.showMessageDialog(null,
                    "El promedio de " + estudiante.getNombre() + " (" + estudiante.getId() + ") es: " + promedio);
        }
    }
}
