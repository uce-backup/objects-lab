package programming.objectslab;

/**
 * Estado de un auto de la flota. Cada constante guarda su nombre para mostrar.
 * Las constantes ya están: completa el atributo, el constructor y los métodos.
 */
public enum EstadoAuto {
    DISPONIBLE("Disponible"),
    ALQUILADO("Alquilado"),
    EN_MANTENIMIENTO("En mantenimiento");

    // TODO: declara el atributo private final String etiqueta.

    EstadoAuto(String etiqueta) {
        // TODO: guarda etiqueta en el atributo.
    }

    /** A2. El nombre para mostrar: "Disponible", "Alquilado" o "En mantenimiento". */
    public String getEtiqueta() {
        return ""; // TODO
    }

    /** A2. true solo si el auto está disponible (DISPONIBLE). */
    public boolean puedeAlquilarse() {
        return false; // TODO
    }
}
