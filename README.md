# Control de recursos económicos para estudiantes universitarios

Proyecto integrador — Programación Avanzada (ITID433), EPN, 2026-B.
Integrantes: Esteban Pila, Erick Veliz.

Programa en Java que permite a un estudiante registrar sus ingresos y gastos del
semestre, controlar su saldo y recibir una alerta cuando supera su límite de gasto semanal.

## Clases (paquete `ec.edu.epn.poo.proyecto`)
- `Estudiante` — titular del presupuesto (por defecto EPN, sirve para cualquier universidad).
- `Movimiento` — clase **abstracta** con lo común a todo movimiento de dinero (descripción, monto, semana).
  - `Ingreso` — hereda de `Movimiento`; dinero recibido (familia, beca, trabajo, otros).
  - `Gasto` — hereda de `Movimiento`; dinero gastado por categoría (alimentación, transporte, materiales, vivienda, otros).
    - `GastoCompartido` — hereda de `Gasto`; gasto dividido entre 2 y 10 personas (solo se descuenta la parte del estudiante).
- `Presupuesto` — guarda todos los movimientos en un arreglo polimórfico `Movimiento[]` y controla el saldo.
- `AppFinanzas` — menú principal (ejecutar esta clase).
- `PruebasReglas` — pruebas exitosas/fallidas de las reglas de negocio, la herencia y el polimorfismo.

## Pilares de la POO en el proyecto
| Pilar | Dónde se aplica |
|---|---|
| Abstracción | `Movimiento` es abstracta y declara `calcularEfecto()` sin implementarlo. |
| Encapsulamiento | Atributos `private`, setters privados con reglas de negocio, `saldo` sin setter, constructor `protected` en `Movimiento`, atributos `final`. |
| Herencia | `Movimiento` → `Ingreso` / `Gasto` → `GastoCompartido`, con `super(...)` y `super.toString()`. |
| Polimorfismo | `Presupuesto.registrar(Movimiento)` usa `calcularEfecto()`, `puedeRegistrarse(...)` y `toString()` según el tipo real de cada objeto. |
