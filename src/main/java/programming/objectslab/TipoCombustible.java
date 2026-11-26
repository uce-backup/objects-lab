package programming.objectslab;

/**
 * Tipo de combustible de un auto. Cada constante guarda su nombre para mostrar.
 * Las constantes ya están: completa el atributo, el constructor y los métodos.
 */
public enum TipoCombustible {
    GASOLINA("Gasolina"),
    DIESEL("Diésel"),
    HIBRIDO("Híbrido"),
    ELECTRICO("Eléctrico");

    // TODO: declara el atributo private final String etiqueta.

    TipoCombustible(String etiqueta) {
        // TODO: guarda etiqueta en el atributo.
    }

    /** A1. El nombre para mostrar: "Gasolina", "Diésel", "Híbrido" o "Eléctrico". */
    public String getEtiqueta() {
        return ""; // TODO
    }

    /** A1. true si el auto carga combustible en una gasolinera: todos menos ELECTRICO. */
    public boolean usaCombustible() {
        return false; // TODO
    }
}
