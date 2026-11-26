package programming.objectslab;

/**
 * Puesto de estacionamiento de la flota: guarda la referencia al auto estacionado, o null si está libre.
 */
public class PuestoEstacionamiento {

    // TODO: declara los atributos private codigo (String) y auto (Auto, null si el puesto está libre).

    // ---------------------------------------------------------------- Parte C ★★★

    /** C1. Crea un puesto libre con su código, por ejemplo "P-01". */
    public PuestoEstacionamiento(String codigo) {
        // TODO
    }

    public String getCodigo() {
        return null; // TODO
    }

    /** C1. El auto estacionado, o null si el puesto está libre. */
    public Auto getAuto() {
        return null; // TODO
    }

    /** C1. true si no hay auto. */
    public boolean estaLibre() {
        return false; // TODO
    }

    /**
     * C2. Estaciona auto si el puesto está libre, auto no es null y el auto no está alquilado
     * (ALQUILADO). Devuelve true si lo estacionó.
     */
    public boolean estacionar(Auto auto) {
        return false; // TODO
    }

    /** C3. Saca el auto: devuelve su referencia y deja el puesto libre. Si estaba libre, devuelve null. */
    public Auto sacar() {
        return null; // TODO
    }

    /**
     * C4. Mueve el auto de este puesto a otro si este puesto tiene auto, otro no es null, otro no es
     * este mismo puesto y otro está libre. Devuelve true si lo movió; si no, no cambia nada.
     */
    public boolean moverA(PuestoEstacionamiento otro) {
        return false; // TODO
    }

    /** C5. "P-01: libre" o "P-01: PBA-1234 (Toyota)". */
    public String describir() {
        return ""; // TODO
    }
}
