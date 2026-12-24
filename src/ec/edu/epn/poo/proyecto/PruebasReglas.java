package ec.edu.epn.poo.proyecto;

import java.util.Locale;

/**
 * Pruebas de las reglas de negocio.
 * Los datos de Estudiante, Ingreso y Gasto solo se fijan al crearlos,
 * así que las pruebas crean objetos con datos válidos (prueba exitosa)
 * y con datos inválidos (prueba fallida) y revisan qué valor quedó guardado.
 * En Presupuesto se prueban sus operaciones públicas y al final
 * se prueba la herencia y el polimorfismo de Movimiento.
 */
public class PruebasReglas {

	private static int total = 0;
	private static int superadas = 0;

	public static void main(String[] args) {
		System.out.println("=========== PRUEBAS DE REGLAS DE NEGOCIO ===========");

		// ---------- Estudiante ----------
		System.out.println("\n[Estudiante]");
		Estudiante e = new Estudiante("Esteban Pila", "202312345", "Tecnologías de la Información");
		verificar("P01", "datos válidos, sin universidad",
				e.toString().equals("Esteban Pila (202312345) - Tecnologías de la Información, EPN"),
				e.toString());
		Estudiante e2 = new Estudiante("   ", "202354321", "Software", "Universidad Central");
		verificar("P02", "nombre vacío -> \"Sin nombre\"",
				e2.getNombre().equals("Sin nombre"), e2.toString());
		Estudiante e3 = new Estudiante("Erick Veliz", "20A3", "Software");
		verificar("P03", "código \"20A3\" -> \"000000\"",
				e3.toString().contains("(000000)"), e3.toString());
		Estudiante e4 = new Estudiante("Ana Pérez", "1234567", "Electrónica", "  ");
		verificar("P04", "universidad vacía -> EPN",
				e4.toString().endsWith(", EPN"), e4.toString());

		// ---------- Gasto ----------
		System.out.println("\n[Gasto]");
		Gasto g1 = new Gasto("Almuerzo", "alimentación", 3.50, 1);
		verificar("P05", "categoría \"alimentación\"",
				g1.getCategoria().equals("Alimentación"), g1.toString());
		Gasto g2 = new Gasto("Juego", "Videojuegos", 20.00, 2);
		verificar("P06", "categoría inválida -> \"Otros\"",
				g2.getCategoria().equals("Otros"), g2.toString());
		Gasto g3 = new Gasto("Error", "Transporte", -10, 3);
		verificar("P07", "monto -10 -> 0.0",
				g3.getMonto() == 0.0, g3.toString());
		Gasto g4 = new Gasto("Copias", "Materiales", 1.20, 20);
		verificar("P08", "semana 20 -> 1",
				g4.getSemana() == 1, g4.toString());

		// ---------- Ingreso ----------
		System.out.println("\n[Ingreso]");
		Ingreso i1 = new Ingreso("Beca EPN", "beca", 200.00, 1);
		verificar("P09", "fuente \"beca\" -> \"Beca\"",
				i1.toString().endsWith("[Beca]"), i1.toString());
		Ingreso i2 = new Ingreso("Nada", "Familia", 0, 1);
		verificar("P10", "monto 0 -> 0.0",
				i2.getMonto() == 0.0, i2.toString());

		// ---------- Presupuesto ----------
		System.out.println("\n[Presupuesto]");
		Presupuesto p0 = new Presupuesto(e, -5);
		verificar("P11", "límite -5 al crear -> 50.0",
				p0.getLimiteSemanal() == 50.0, "límite = " + p0.getLimiteSemanal());
		Presupuesto p = new Presupuesto(e, 40.0);
		verificar("P12", "setLimiteSemanal(-5) rechazado",
				!p.setLimiteSemanal(-5), "límite = " + p.getLimiteSemanal());
		verificar("P13", "registrar(ingreso mesada $120)",
				p.registrar(new Ingreso("Mesada", "Familia", 120.00, 1)),
				"saldo = " + p.getSaldo());
		verificar("P14", "registrar(ingreso monto 0) rechazado",
				!p.registrar(i2), "saldo = " + p.getSaldo());
		verificar("P15", "registrar(gasto pasajes $15)",
				p.registrar(new Gasto("Pasajes", "Transporte", 15.00, 1)),
				"saldo = " + p.getSaldo());
		verificar("P16", "registrar(gasto laptop $800) rechazado",
				!p.registrar(new Gasto("Laptop", "Materiales", 800.00, 2)),
				"saldo = " + p.getSaldo());
		verificar("P17", "registrar(gasto libro $30)",
				p.registrar(new Gasto("Libro de Física", "Materiales", 30.00, 1)),
				"saldo = " + p.getSaldo());
		verificar("P18", "semana 1: $45 > $40 -> alerta",
				p.superaLimite(1), "gastó = " + p.calcularGastoDeSemana(1));

		// ---------- Herencia y polimorfismo ----------
		System.out.println("\n[Herencia y polimorfismo]");
		Movimiento m1 = new Ingreso("Sueldo", "Trabajo", 80.00, 2);     // upcasting
		Movimiento m2 = new Gasto("Taxi", "Transporte", 6.00, 2);       // upcasting
		verificar("P19", "Ingreso como Movimiento: efecto +80",
				m1.calcularEfecto() == 80.0, m1.toString());
		verificar("P20", "Gasto como Movimiento: efecto -6",
				m2.calcularEfecto() == -6.0, m2.toString());
		GastoCompartido arriendo = new GastoCompartido("Arriendo", "Vivienda", 300.00, 2, 3);
		verificar("P21", "compartido $300 entre 3 -> $100",
				arriendo.getMonto() == 100.0, arriendo.toString());
		GastoCompartido pizza = new GastoCompartido("Pizza", "Alimentación", 18.00, 2, 1);
		verificar("P22", "compartido entre 1 -> se asume 2",
				pizza.getMonto() == 9.0, pizza.toString());
		verificar("P23", "compartido ES UN Gasto y un Movimiento",
				arriendo instanceof Gasto && arriendo instanceof Movimiento, "instanceof = true");

		Presupuesto p2 = new Presupuesto(e, 150.0);
		Movimiento[] lista = {
			new Ingreso("Beca", "Beca", 400.00, 2),
			arriendo,
			new Gasto("Cuadernos", "Materiales", 12.00, 2),
			m2
		};
		for (Movimiento m : lista) {          // un mismo llamado, distinto comportamiento
			p2.registrar(m);
		}
		verificar("P24", "saldo = 400 - 100 - 12 - 6",
				p2.getSaldo() == 282.0, "saldo = " + p2.getSaldo());
		verificar("P25", "Vivienda solo suma la parte ($100)",
				p2.calcularGastoPorCategoria("Vivienda") == 100.0,
				"vivienda = " + p2.calcularGastoPorCategoria("Vivienda"));
		verificar("P26", "gasto compartido sin saldo rechazado",
				!p2.registrar(new GastoCompartido("Viaje", "Otros", 1200.00, 3, 2)),
				"saldo = " + p2.getSaldo());

		// Líneas que NO COMPILAN a propósito (encapsulamiento):
		// p.saldo = 1000000;       // saldo es private y no tiene setter
		// g1.setMonto(4000);       // setMonto es private: un gasto no cambia después de crearse
		// e.setCodigo("999999");   // setCodigo es private: el código se fija al crear al estudiante
		// new Movimiento("X", 10, 1);  // Movimiento es abstracta: no se pueden crear objetos
		// m1.getCategoria();       // m1 es de tipo Movimiento: solo ve los métodos de Movimiento

		System.out.println("\n----------------------------------------------------");
		System.out.printf(Locale.US, "Pruebas superadas: %d de %d%n", superadas, total);
	}

	// Revisa si la condición esperada se cumplió y muestra el estado del objeto
	private static void verificar(String id, String caso, boolean condicion, String estado) {
		total++;
		String marca;
		if (condicion) {
			marca = "[OK]";
			superadas++;
		} else {
			marca = "[FALLA]";
		}
		System.out.printf("%s %-38s %-8s %s%n", id, caso, marca, estado);
	}
}
