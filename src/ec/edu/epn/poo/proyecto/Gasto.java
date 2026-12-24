package ec.edu.epn.poo.proyecto;

/**
 * HERENCIA: un Gasto ES UN Movimiento que resta dinero del saldo.
 * Hereda descripción, monto y semana; solo agrega la categoría.
 * Un gasto no cambia después de crearse, por eso su setter es privado.
 */
public class Gasto extends Movimiento {
	private String categoria;

	public static final String[] CATEGORIAS =
		{"Alimentación", "Transporte", "Materiales", "Vivienda", "Otros"};

	public Gasto(String descripcion, String categoria, double monto, int semana) {
		super(descripcion, monto, semana);   // el padre valida lo común
		if (!setCategoria(categoria)) {
			this.categoria = "Otros";
		}
	}

	// ---------- Getter ----------
	// Presupuesto lo usa para calcular el gasto por categoría
	public String getCategoria() {
		return categoria;
	}

	// POLIMORFISMO: implementación del método abstracto del padre
	@Override
	public double calcularEfecto() {
		return -getMonto();        // el dinero sale: resta del saldo
	}

	// Regla RN8: no se puede gastar más de lo que se tiene (saldo nunca negativo).
	// Sobrescribe la regla del padre y la amplía: primero revisa la regla común
	// con super.puedeRegistrarse(...) y luego agrega la suya.
	@Override
	public boolean puedeRegistrarse(double saldoActual) {
		return super.puedeRegistrarse(saldoActual) && getMonto() <= saldoActual;
	}

	// Regla RN4: la categoría debe ser una de la lista CATEGORIAS
	private boolean setCategoria(String categoria) {
		if (!esCategoriaValida(categoria)) {
			return false;
		}
		for (String c : CATEGORIAS) {
			if (c.equalsIgnoreCase(categoria.strip())) {
				this.categoria = c;    // se guarda con el formato oficial de la lista
			}
		}
		return true;
	}

	// Método static público: AppFinanzas lo usa para validar antes de crear el Gasto
	public static boolean esCategoriaValida(String categoria) {
		if (categoria == null) {
			return false;
		}
		for (String c : CATEGORIAS) {
			if (c.equalsIgnoreCase(categoria.strip())) {
				return true;
			}
		}
		return false;
	}

	// Sobrescritura que reutiliza el toString() del padre y le agrega la categoría
	@Override
	public String toString() {
		return super.toString() + "  [" + categoria + "]";
	}
}
