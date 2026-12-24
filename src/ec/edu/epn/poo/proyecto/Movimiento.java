package ec.edu.epn.poo.proyecto;

import java.util.Locale;

/**
 * ABSTRACCIÓN: representa cualquier movimiento de dinero del estudiante.
 * Reúne lo que Ingreso y Gasto tienen en común (descripción, monto, semana)
 * y deja abstracto lo que cada uno hace distinto: cómo afecta al saldo.
 *
 * Es abstracta porque un "movimiento" a secas no existe:
 * siempre es un Ingreso o un Gasto.
 */
public abstract class Movimiento {
	// ENCAPSULAMIENTO: private, ni siquiera las clases hijas los tocan directamente
	private String descripcion;
	private double monto;
	private int semana;          // semana del semestre en la que ocurrió

	// Reglas comunes a todos los movimientos
	public static final double MONTO_MAXIMO = 5000.0;
	public static final int SEMANAS_SEMESTRE = 16;

	// protected: solo lo usan las clases hijas con super(...)
	protected Movimiento(String descripcion, double monto, int semana) {
		if (!setDescripcion(descripcion)) {
			this.descripcion = "Sin descripción";
		}
		if (!setMonto(monto)) {
			this.monto = 0.0;      // un movimiento de 0 no se acepta en el presupuesto
		}
		if (!setSemana(semana)) {
			this.semana = 1;
		}
	}

	// ---------- Getters ----------
	public double getMonto() {
		return monto;
	}

	public int getSemana() {
		return semana;
	}

	// ---------- Métodos que definen el comportamiento ----------
	// Método abstracto: cada hija DEBE decir cómo cambia el saldo
	// (+monto si entra dinero, -monto si sale).
	public abstract double calcularEfecto();

	// Regla RN7: solo se registra un movimiento con monto mayor que 0.
	// Las hijas pueden sobrescribirla para agregar sus propias reglas.
	public boolean puedeRegistrarse(double saldoActual) {
		return monto > 0;
	}

	// ---------- Setters privados con reglas de negocio ----------
	private boolean setDescripcion(String descripcion) {
		if (descripcion != null && !descripcion.strip().isEmpty()) {
			this.descripcion = descripcion.strip();
			return true;
		}
		return false;
	}

	// Regla RN3: el monto debe ser mayor que 0 y no superar el máximo
	private boolean setMonto(double monto) {
		if (monto > 0 && monto <= MONTO_MAXIMO) {
			this.monto = monto;
			return true;
		}
		return false;
	}

	// Regla RN5: la semana va de 1 a 16
	private boolean setSemana(int semana) {
		if (semana >= 1 && semana <= SEMANAS_SEMESTRE) {
			this.semana = semana;
			return true;
		}
		return false;
	}

	// calcularEfecto() se resuelve en tiempo de ejecución (ligadura dinámica):
	// un Ingreso muestra +, un Gasto muestra -
	@Override
	public String toString() {
		return String.format(Locale.US, "Sem %2d  %-22s %+9.2f",
				semana, descripcion, calcularEfecto());
	}
}
