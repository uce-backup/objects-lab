package programming.objectslab;

/**
 * Programa que usa las clases del laboratorio para mostrar alias, null y el paso de referencias.
 * Ya está completo: no lo modifiques. Ejecútalo cuando completes las partes A, B y C (antes puede
 * detenerse con NullPointerException, porque algunos métodos todavía devuelven null).
 * Los comentarios dicen qué objetos quedan elegibles para el recolector de basura.
 */
public class AutosApp {

    public static void main(String[] args) {
        final int KM_VIAJE = 120;
        Auto sedan = new Auto("PBA-1234", "Toyota", TipoCombustible.GASOLINA, 15000);
        Auto alias = sedan;            // otra referencia al mismo Toyota
        // otro objeto, con los mismos datos
        Auto gemelo = new Auto("PBA-1234", "Toyota", TipoCombustible.GASOLINA, 15000);
        Auto electrico = new Auto("PCD-5678", "BYD", TipoCombustible.ELECTRICO, 3000);
        PuestoEstacionamiento entrada = new PuestoEstacionamiento("P-01");
        PuestoEstacionamiento fondo = new PuestoEstacionamiento("P-02");

        System.out.println(sedan.describir());
        System.out.println(ServicioAutos.comparar(sedan, alias));      // Mismo auto
        System.out.println(ServicioAutos.comparar(sedan, gemelo));     // Misma placa
        System.out.println(ServicioAutos.comparar(sedan, null));       // Falta un auto

        // registrarViaje recibe una copia de la referencia: el viaje queda en el mismo objeto de sedan
        ServicioAutos.registrarViaje(alias, KM_VIAJE);
        System.out.println("Kilometraje del sedán: " + sedan.getKilometraje());
        System.out.println("Menos usado: " + sedan.elegirMenosUsado(electrico).getPlaca());

        entrada.estacionar(electrico);
        electrico = null;           // el BYD sigue alcanzable: el puesto P-01 lo referencia
        entrada.moverA(fondo);
        System.out.println(entrada.describir());
        System.out.println(fondo.describir());

        Auto saliente = fondo.sacar();
        System.out.println(fondo.describir());
        System.out.println("Salió: " + saliente.describir());
        saliente = null;            // ya nadie apunta al BYD: queda elegible para el recolector
        gemelo = null;              // el gemelo también queda elegible
        alias = null;               // el Toyota NO queda elegible: sedan lo sigue apuntando
        System.out.println(sedan.describir());
    }
}
