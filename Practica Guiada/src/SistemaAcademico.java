import java.util.ArrayList;
import java.util.HashMap;

public class SistemaAcademico {

    static ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();
    static HashMap<String, ArrayList<Double>> registroCalificaciones = new HashMap<>();

    public static void agregarEstudiante(String nombre, String id) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoVacioException("El nombre no puede ser vacío");
        }

        if (id == null || id.trim().isEmpty()) {
            throw new DatoVacioException("El ID no puede ser vacío");
        }

        listaEstudiantes.add(new Estudiante(nombre, id));
    }


    public static Estudiante buscarEstudiante(String dato) {
        for (Estudiante e : listaEstudiantes) {
            if (e.getNombre().equalsIgnoreCase(dato) ||
                    e.getId().equalsIgnoreCase(dato)) {
                return e;
            }
        }
        return null;
    }

    public static void agregarCalificacionPorId(String id, double calificacion) throws CalificacionFueraDeRangoException {

        if (calificacion < 0 || calificacion > 10) {
            throw new CalificacionFueraDeRangoException("La calificación debe estar entre 0 y 10");
        }

        registroCalificaciones.putIfAbsent(id, new ArrayList<>());
        registroCalificaciones.get(id).add(calificacion);
    }

    public static double calcularPromedio(String id) {

        ArrayList<Double> calificaciones = registroCalificaciones.get(id);

        if (calificaciones == null || calificaciones.isEmpty()) {
            return -1;
        }

        double suma = 0;
        for (double c : calificaciones) suma += c;

        return suma / calificaciones.size();
    }
}
