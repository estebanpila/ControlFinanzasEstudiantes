package ec.edu.epn.poo.proyecto;

import java.util.Locale;

/**
 * HERENCIA de segundo nivel: un GastoCompartido ES UN Gasto que se divide
 * entre varias personas (arriendo, comida en grupo, materiales de un proyecto).
 * Al estudiante solo se le descuenta su parte: montoTotal / personas.
 *
 * Movimiento  <-  Gasto  <-  GastoCompartido
 */
public class GastoCompartido extends Gasto {
	private final int personas;        // final: no cambia después de crearse
	private final double montoTotal;

	public static final int MIN_PERSONAS = 2;
	public static final int MAX_PERSONAS = 10;

	public GastoCompartido(String descripcion, String categoria, double montoTotal,
			int semana, int personas) {
		// Al padre se le pasa solo la parte del estudiante: ese es su monto real
		super(descripcion, categoria, montoTotal / validarPersonas(personas), semana);
		this.personas = validarPersonas(personas);
		this.montoTotal = getMonto() * this.personas;   // 0 si el monto no era válido
	}

	// Regla RN10: un gasto compartido es entre 2 y 10 personas; si no, se asume 2.
	// Es static porque se usa dentro de super(...), antes de que exista el objeto.
	private static int validarPersonas(int personas) {
		if (personas >= MIN_PERSONAS && personas <= MAX_PERSONAS) {
			return personas;
		}
		return MIN_PERSONAS;
	}

	// calcularEfecto() y puedeRegistrarse() NO se sobrescriben:
	// se heredan de Gasto y funcionan igual con la parte del estudiante.

	// Sobrescritura en cadena: Movimiento -> Gasto -> GastoCompartido
	@Override
	public String toString() {
		return super.toString()
				+ String.format(Locale.US, "  (1/%d de %.2f)", personas, montoTotal);
	}
}
