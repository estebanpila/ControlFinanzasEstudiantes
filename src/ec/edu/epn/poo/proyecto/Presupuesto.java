package ec.edu.epn.poo.proyecto;

import java.util.Locale;

/**
 * Presupuesto del semestre de un estudiante: guarda sus movimientos
 * (ingresos y gastos) y controla el saldo disponible.
 *
 * POLIMORFISMO: guarda todos los movimientos en un solo arreglo de tipo
 * Movimiento. Cada posición puede tener un Ingreso, un Gasto o un
 * GastoCompartido, y cada objeto responde a su manera a calcularEfecto(),
 * puedeRegistrarse(...) y toString().
 */
public class Presupuesto {
	private final Estudiante titular;           // final: el dueño no cambia
	private double saldo;                       // NO tiene setter: solo cambia con registrar(...)
	private double limiteSemanal;               // cuánto planea gastar como máximo por semana
	private final Movimiento[] movimientos;     // ingresos y gastos juntos, en orden de registro
	private int numMovimientos;                 // cuántas posiciones están ocupadas

	public static final int MAX_MOVIMIENTOS = 200;

	public Presupuesto(Estudiante titular, double limiteSemanal) {
		this.titular = titular;
		if (!setLimiteSemanal(limiteSemanal)) {
			this.limiteSemanal = 50.0;     // valor sugerido si el dato no es válido
		}
		this.saldo = 0.0;                  // todo presupuesto empieza en cero
		this.movimientos = new Movimiento[MAX_MOVIMIENTOS];
		this.numMovimientos = 0;
	}

	// ---------- Getters ----------
	// AppFinanzas muestra el saldo y el límite en el menú y en las alertas.
	public double getSaldo() {
		return saldo;
	}

	public double getLimiteSemanal() {
		return limiteSemanal;
	}

	// ---------- Setter con regla de negocio ----------
	// Es el único setter público del proyecto: el estudiante puede cambiar
	// su límite desde el menú (opción 6).
	// Regla RN6: el límite semanal debe ser mayor que 0
	public boolean setLimiteSemanal(double limiteSemanal) {
		if (limiteSemanal > 0) {
			this.limiteSemanal = limiteSemanal;
			return true;
		}
		return false;
	}

	// ---------- Operación principal ----------
	// Un solo método para cualquier movimiento (upcasting: recibe Ingreso,
	// Gasto o GastoCompartido como Movimiento). No necesita if por tipo:
	// cada objeto aplica su propia regla y su propio efecto (ligadura dinámica).
	public boolean registrar(Movimiento movimiento) {
		if (movimiento == null || !movimiento.puedeRegistrarse(saldo)) {
			return false;                  // RN7 (monto > 0) y RN8 (saldo suficiente en gastos)
		}
		if (numMovimientos >= MAX_MOVIMIENTOS) {
			return false;                  // el arreglo está lleno
		}
		movimientos[numMovimientos] = movimiento;
		numMovimientos++;
		saldo += movimiento.calcularEfecto();   // +monto o -monto según el tipo real
		return true;
	}

	// ---------- Consultas y reportes ----------
	// instanceof pregunta el tipo real del objeto guardado en el arreglo
	public double calcularTotalIngresos() {
		double total = 0;
		for (int i = 0; i < numMovimientos; i++) {
			if (movimientos[i] instanceof Ingreso) {
				total += movimientos[i].getMonto();
			}
		}
		return total;
	}

	public double calcularTotalGastos() {
		double total = 0;
		for (int i = 0; i < numMovimientos; i++) {
			if (movimientos[i] instanceof Gasto) {      // incluye GastoCompartido
				total += movimientos[i].getMonto();
			}
		}
		return total;
	}

	// Downcasting seguro: solo un Gasto tiene categoría
	public double calcularGastoPorCategoria(String categoria) {
		double total = 0;
		for (int i = 0; i < numMovimientos; i++) {
			if (movimientos[i] instanceof Gasto g && g.getCategoria().equalsIgnoreCase(categoria)) {
				total += g.getMonto();
			}
		}
		return total;
	}

	public double calcularGastoDeSemana(int semana) {
		double total = 0;
		for (int i = 0; i < numMovimientos; i++) {
			if (movimientos[i] instanceof Gasto && movimientos[i].getSemana() == semana) {
				total += movimientos[i].getMonto();
			}
		}
		return total;
	}

	// Regla RN9: avisar cuando lo gastado en una semana supera el límite
	public boolean superaLimite(int semana) {
		return calcularGastoDeSemana(semana) > limiteSemanal;
	}

	// Porcentaje de los ingresos que ya se gastó
	public double calcularPorcentajeGastado() {
		double ingresosTotales = calcularTotalIngresos();
		if (ingresosTotales == 0) {
			return 0;                      // evita dividir para cero
		}
		return calcularTotalGastos() / ingresosTotales * 100;
	}

	// Cada println llama al toString() del tipo real (Ingreso, Gasto o GastoCompartido)
	public void mostrarMovimientos() {
		System.out.println("--- Movimientos del semestre ---");
		if (numMovimientos == 0) {
			System.out.println("(sin movimientos)");
		}
		for (int i = 0; i < numMovimientos; i++) {
			System.out.println(movimientos[i]);
		}
	}

	public void mostrarResumen() {
		System.out.println("Estudiante: " + titular);
		System.out.printf(Locale.US, "Total ingresos:   %10.2f%n", calcularTotalIngresos());
		System.out.printf(Locale.US, "Total gastos:     %10.2f%n", calcularTotalGastos());
		System.out.printf(Locale.US, "Saldo disponible: %10.2f%n", saldo);
		System.out.printf(Locale.US, "Gastado:          %9.1f %%%n", calcularPorcentajeGastado());
		System.out.println("Gasto por categoría:");
		for (String c : Gasto.CATEGORIAS) {
			System.out.printf(Locale.US, "  %-13s %8.2f%n", c, calcularGastoPorCategoria(c));
		}
	}

	@Override
	public String toString() {
		return String.format(Locale.US, "Presupuesto de %s: saldo $%.2f, límite semanal $%.2f",
				titular.getNombre(), saldo, limiteSemanal);
	}
}
