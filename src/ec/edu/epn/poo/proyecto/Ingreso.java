package ec.edu.epn.poo.proyecto;

/**
 * HERENCIA: un Ingreso ES UN Movimiento que suma dinero al saldo.
 * Hereda descripción, monto y semana; solo agrega la fuente.
 * Un ingreso no cambia después de crearse, por eso su setter es privado.
 */
public class Ingreso extends Movimiento {
	private String fuente;      // de dónde viene el dinero

	public static final String[] FUENTES = {"Familia", "Beca", "Trabajo", "Otros"};

	public Ingreso(String descripcion, String fuente, double monto, int semana) {
		super(descripcion, monto, semana);   // el padre valida lo común
		if (!setFuente(fuente)) {
			this.fuente = "Otros";
		}
	}

	// POLIMORFISMO: implementación del método abstracto del padre
	@Override
	public double calcularEfecto() {
		return getMonto();         // el dinero entra: suma al saldo
	}

	// Regla RN4: la fuente debe ser una de la lista FUENTES
	private boolean setFuente(String fuente) {
		if (!esFuenteValida(fuente)) {
			return false;
		}
		for (String f : FUENTES) {
			if (f.equalsIgnoreCase(fuente.strip())) {
				this.fuente = f;     // se guarda con el formato oficial de la lista
			}
		}
		return true;
	}

	// Método static público: AppFinanzas lo usa para validar antes de crear el Ingreso
	public static boolean esFuenteValida(String fuente) {
		if (fuente == null) {
			return false;
		}
		for (String f : FUENTES) {
			if (f.equalsIgnoreCase(fuente.strip())) {
				return true;
			}
		}
		return false;
	}

	// Sobrescritura que reutiliza el toString() del padre y le agrega la fuente
	@Override
	public String toString() {
		return super.toString() + "  [" + fuente + "]";
	}
}
