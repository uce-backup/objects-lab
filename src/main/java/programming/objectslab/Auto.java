package programming.objectslab;

/**
 * Auto de una flota de alquiler: placa, marca, kilometraje, tipo de combustible y estado.
 *
 * Declara los atributos que pide el README y completa el constructor y cada método. Mientras un
 * método no esté completo, sus pruebas fallan: es lo esperado.
 */
public class Auto {

    /** Placa que se guarda si la placa llega null o vacía. */
    private static final String PLACA_DESCONOCIDA = "SIN-PLACA";
    /** Marca que se guarda si la marca llega null o vacía. */
    private static final String MARCA_DESCONOCIDA = "Sin marca";

    // TODO: declara los atributos private placa, marca, kilometraje, tipoCombustible y estado.

    // ---------------------------------------------------------------- Parte A ★

    /**
     * A3. Crea un auto disponible (DISPONIBLE). Si la placa o la marca llegan null o vacías, guarda
     * PLACA_DESCONOCIDA o MARCA_DESCONOCIDA; si el combustible llega null, GASOLINA; si el kilometraje
     * es negativo, 0.
     */
    public Auto(String placa, String marca, TipoCombustible tipoCombustible, int kilometraje) {
        // TODO
    }

    public String getPlaca() {
        return null; // TODO
    }

    public String getMarca() {
        return null; // TODO
    }

    public int getKilometraje() {
        return 0; // TODO
    }

    public TipoCombustible getTipoCombustible() {
        return null; // TODO
    }

    public EstadoAuto getEstado() {
        return null; // TODO
    }

    /** A4. Si el estado lo permite (puedeAlquilarse), pasa a ALQUILADO y devuelve true; si no, false. */
    public boolean alquilar() {
        return false; // TODO
    }

    /**
     * A4. Si el auto está alquilado y kilometros no es negativo, suma los kilómetros, pasa a DISPONIBLE
     * y devuelve true. En otro caso no cambia nada y devuelve false.
     */
    public boolean devolver(int kilometros) {
        return false; // TODO
    }

    /** A5. Si el auto está disponible, pasa a EN_MANTENIMIENTO y devuelve true; si no, devuelve false. */
    public boolean enviarAMantenimiento() {
        return false; // TODO
    }

    /** A5. Si el auto está en mantenimiento, vuelve a DISPONIBLE y devuelve true; si no, devuelve false. */
    public boolean terminarMantenimiento() {
        return false; // TODO
    }

    /** A6. Por ejemplo: "PBA-1234 · Toyota · Gasolina · 15000 km · Disponible". */
    public String describir() {
        return ""; // TODO
    }

    // ---------------------------------------------------------------- Parte B ★★

    /** B1. true si otro es este mismo objeto (la misma referencia). Con null, false. */
    public boolean esMismoAuto(Auto otro) {
        return false; // TODO
    }

    /** B2. true si otro tiene la misma placa (con equals), aunque sea otro objeto. Con null, false. */
    public boolean tieneMismaPlaca(Auto otro) {
        return false; // TODO
    }

    /**
     * B3. Devuelve el auto con menos kilómetros: this u otro (la referencia, no una copia). Si empatan
     * o si otro es null, devuelve this.
     */
    public Auto elegirMenosUsado(Auto otro) {
        return null; // TODO
    }
}
