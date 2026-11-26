package programming.objectslab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas visibles del laboratorio. No las modifiques: el docente califica con estas y con otras
 * pruebas adicionales.
 */
class LaboratorioObjetosTest {

    private static Auto crearToyota() {
        return new Auto("PBA-1234", "Toyota", TipoCombustible.GASOLINA, 15000);
    }

    // Parte A

    @Test
    @DisplayName("A1. TipoCombustible: etiquetas para mostrar y si usa combustible")
    void tipoCombustible() {
        assertEquals("Diésel", TipoCombustible.DIESEL.getEtiqueta());
        assertEquals("Eléctrico", TipoCombustible.ELECTRICO.getEtiqueta());
        assertTrue(TipoCombustible.HIBRIDO.usaCombustible());
        assertFalse(TipoCombustible.ELECTRICO.usaCombustible());
    }

    @Test
    @DisplayName("A2. EstadoAuto: etiquetas para mostrar; solo DISPONIBLE se puede alquilar")
    void estadoAuto() {
        assertEquals("En mantenimiento", EstadoAuto.EN_MANTENIMIENTO.getEtiqueta());
        assertTrue(EstadoAuto.DISPONIBLE.puedeAlquilarse());
        assertFalse(EstadoAuto.ALQUILADO.puedeAlquilarse());
    }

    @Test
    @DisplayName("A3. El constructor guarda los datos y deja el auto disponible")
    void constructor() {
        Auto auto = crearToyota();
        assertEquals("PBA-1234", auto.getPlaca());
        assertEquals("Toyota", auto.getMarca());
        assertEquals(15000, auto.getKilometraje());
        assertSame(TipoCombustible.GASOLINA, auto.getTipoCombustible());
        assertSame(EstadoAuto.DISPONIBLE, auto.getEstado());
    }

    @Test
    @DisplayName("A4. Alquilar y devolver con 250 km")
    void alquilarYDevolver() {
        Auto auto = crearToyota();
        assertTrue(auto.alquilar());
        assertSame(EstadoAuto.ALQUILADO, auto.getEstado());
        assertTrue(auto.devolver(250));
        assertEquals(15250, auto.getKilometraje());
        assertSame(EstadoAuto.DISPONIBLE, auto.getEstado());
    }

    @Test
    @DisplayName("A5. Mantenimiento: entra disponible y sale disponible")
    void mantenimiento() {
        Auto auto = crearToyota();
        assertTrue(auto.enviarAMantenimiento());
        assertSame(EstadoAuto.EN_MANTENIMIENTO, auto.getEstado());
        assertFalse(auto.alquilar());
        assertTrue(auto.terminarMantenimiento());
        assertSame(EstadoAuto.DISPONIBLE, auto.getEstado());
    }

    @Test
    @DisplayName("A6. Descripción del auto")
    void describir() {
        assertEquals("PBA-1234 · Toyota · Gasolina · 15000 km · Disponible", crearToyota().describir());
    }

    // Parte B

    @Test
    @DisplayName("B1. esMismoAuto: true con un alias, false con otro objeto de mismos datos")
    void esMismoAuto() {
        Auto auto = crearToyota();
        Auto alias = auto;
        Auto gemelo = crearToyota();
        assertTrue(auto.esMismoAuto(alias));
        assertFalse(auto.esMismoAuto(gemelo));
    }

    @Test
    @DisplayName("B2. tieneMismaPlaca: true con otro objeto de la misma placa")
    void tieneMismaPlaca() {
        Auto auto = crearToyota();
        Auto gemelo = crearToyota();
        Auto otro = new Auto("PCD-5678", "BYD", TipoCombustible.ELECTRICO, 3000);
        assertTrue(auto.tieneMismaPlaca(gemelo));
        assertFalse(auto.tieneMismaPlaca(otro));
    }

    @Test
    @DisplayName("B3. elegirMenosUsado devuelve la referencia al auto con menos kilómetros")
    void elegirMenosUsado() {
        Auto auto = crearToyota();
        Auto electrico = new Auto("PCD-5678", "BYD", TipoCombustible.ELECTRICO, 3000);
        assertSame(electrico, auto.elegirMenosUsado(electrico));
        assertSame(electrico, electrico.elegirMenosUsado(auto));
    }

    @Test
    @DisplayName("B4. registrarViaje cambia el mismo objeto que tiene quien llama")
    void registrarViaje() {
        Auto auto = crearToyota();
        Auto alias = auto;
        assertTrue(ServicioAutos.registrarViaje(alias, 120));
        assertEquals(15120, auto.getKilometraje());
        assertSame(EstadoAuto.DISPONIBLE, auto.getEstado());
    }

    @Test
    @DisplayName("B5. comparar: mismo auto, misma placa, distintos y falta un auto")
    void comparar() {
        Auto auto = crearToyota();
        Auto otro = new Auto("PCD-5678", "BYD", TipoCombustible.ELECTRICO, 3000);
        assertEquals("Mismo auto", ServicioAutos.comparar(auto, auto));
        assertEquals("Misma placa", ServicioAutos.comparar(auto, crearToyota()));
        assertEquals("Autos distintos", ServicioAutos.comparar(auto, otro));
        assertEquals("Falta un auto", ServicioAutos.comparar(auto, null));
    }

    // Parte C

    @Test
    @DisplayName("C1. Un puesto nuevo está libre")
    void puestoNuevoEstaLibre() {
        PuestoEstacionamiento puesto = new PuestoEstacionamiento("P-01");
        assertTrue(puesto.estaLibre());
        assertNull(puesto.getAuto());
        assertEquals("P-01: libre", puesto.describir());
    }

    @Test
    @DisplayName("C2. Estacionar guarda la referencia al auto")
    void estacionar() {
        PuestoEstacionamiento puesto = new PuestoEstacionamiento("P-01");
        Auto auto = crearToyota();
        assertTrue(puesto.estacionar(auto));
        assertSame(auto, puesto.getAuto());
        assertFalse(puesto.estaLibre());
        assertEquals("P-01: PBA-1234 (Toyota)", puesto.describir());
    }

    @Test
    @DisplayName("C3. sacar devuelve el mismo auto y suelta la referencia")
    void sacar() {
        PuestoEstacionamiento puesto = new PuestoEstacionamiento("P-01");
        Auto auto = crearToyota();
        puesto.estacionar(auto);
        assertSame(auto, puesto.sacar());
        assertTrue(puesto.estaLibre());
        assertNull(puesto.getAuto());
    }

    @Test
    @DisplayName("C4. moverA pasa el auto a un puesto libre")
    void moverA() {
        PuestoEstacionamiento entrada = new PuestoEstacionamiento("P-01");
        PuestoEstacionamiento fondo = new PuestoEstacionamiento("P-02");
        Auto auto = crearToyota();
        entrada.estacionar(auto);
        assertTrue(entrada.moverA(fondo));
        assertTrue(entrada.estaLibre());
        assertSame(auto, fondo.getAuto());
    }
}
