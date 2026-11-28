# Plan de Implementación — Sistema de Préstamos

## 1. Modelo de Datos (MySQL — base `java18`)

### Tablas

| Tabla | Columnas | Notas |
|---|---|---|
| `clientes` | `id` INT PK AUTO_INCREMENT, `nombre` VARCHAR(100), `apellido` VARCHAR(100) | |
| `monedas` | `id` INT PK AUTO_INCREMENT, `descripcion` VARCHAR(50), `simbolo` VARCHAR(5) | Maestro. Ej: "Pesos argentinos", "$" |
| `tasas` | `id` INT PK AUTO_INCREMENT, `fecha_desde` DATE, `fecha_hasta` DATE, `id_moneda` INT FK→monedas, `tasa` DECIMAL(10,4) | Una tasa vigente por moneda en un rango de fechas |
| `cuentas` | `id` INT PK AUTO_INCREMENT, `numero` VARCHAR(20), `id_moneda` INT FK→monedas, `sucursal` VARCHAR(50), `tipo` VARCHAR(20), `id_cliente` INT FK→clientes | Relación cliente–cuenta |

### Script SQL

Crear un archivo `prestamos-schema.sql` con los CREATE TABLE + INSERT de datos iniciales (al menos 1 moneda "Pesos" y 1 tasa vigente).

---

## 2. Capa Java — Estructura de Paquetes

Seguir la convención existente del proyecto. Todo dentro de `src/main/java/prestamos/`:

```
prestamos/
├── domain/
│   ├── ClienteEntity.java
│   ├── CuentaEntity.java
│   ├── MonedaEntity.java
│   ├── TasaEntity.java
│   ├── ClienteDAO.java          (interface)
│   ├── CuentaDAO.java           (interface)
│   ├── MonedaDAO.java           (interface)
│   └── TasaDAO.java             (interface)
├── infrastructure/
│   ├── MysqlClienteDAOImpl.java
│   ├── MysqlCuentaDAOImpl.java
│   ├── MysqlMonedaDAOImpl.java
│   └── MysqlTasaDAOImpl.java
├── application/
│   └── SimuladorPrestamo.java
└── dto/
    ├── ClienteDTO.java
    ├── CuentaDTO.java
    ├── MonedaDTO.java
    ├── TasaDTO.java
    └── SimulacionResultadoDTO.java
```

---

## 3. Entidades y DTOs

### Entities (domain)
Cada entity mapea 1:1 a su tabla. Campos con tipos Java que correspondan a los SQL.

### DTOs
- `ClienteDTO`, `CuentaDTO`, `MonedaDTO`, `TasaDTO` — para transporte request/response.
- `SimulacionResultadoDTO` — resultado del cálculo: monto solicitado, tasa aplicada, cantidad de cuotas, valor de cuota, total a pagar, moneda.

---

## 4. DAOs (interfaces + implementaciones MySQL)

Cada DAO usa `DbManager.getConnection()` (ya existente en `clase6.DbManager`).

| DAO | Métodos mínimos |
|---|---|
| `ClienteDAO` | `buscarPorId(int)`, `listar()`, `crear(ClienteDTO)` |
| `CuentaDAO` | `buscarPorCliente(int idCliente)`, `crear(CuentaDTO)` |
| `MonedaDAO` | `buscarPorId(int)`, `listar()` |
| `TasaDAO` | `buscarVigente(int idMoneda, LocalDate fecha)`, `listar()` |

---

## 5. Lógica de Simulación (`SimuladorPrestamo`)

Responsabilidad: dado un monto, una moneda y una cantidad de cuotas, buscar la tasa vigente y calcular el préstamo con sistema francés (cuota fija).

**Inputs**: `idCliente`, `idMoneda`, `monto`, `cantidadCuotas`
**Output**: `SimulacionResultadoDTO`

Fórmula cuota fija:
```
cuota = monto * (tasa * (1 + tasa)^n) / ((1 + tasa)^n - 1)
```
Donde `tasa` es la tasa mensual y `n` la cantidad de cuotas.

**Validaciones**:
- El cliente debe existir
- El cliente debe tener al menos una cuenta en la moneda solicitada
- Debe existir una tasa vigente para la moneda a la fecha actual
- Monto > 0, cuotas > 0

---

## 6. Servlets

Todos en paquete `servlet`, anotados con `@WebServlet`, devolviendo JSON via Jackson `ObjectMapper` (mismo patrón que `ProductoServlet`).

| Servlet | URL | Métodos HTTP | Función |
|---|---|---|---|
| `ClienteServlet` | `/api/cliente` | GET (por id o listar), POST (crear) | ABM clientes |
| `CuentaServlet` | `/api/cuenta` | GET (por idCliente), POST (crear) | Cuentas de un cliente |
| `MonedaServlet` | `/api/moneda` | GET (listar) | Solo lectura — datos maestros |
| `TasaServlet` | `/api/tasa` | GET (listar, vigente por moneda) | Solo lectura — datos maestros |
| `SimulacionServlet` | `/api/simulacion` | POST | Recibe idCliente, idMoneda, monto, cuotas → devuelve SimulacionResultadoDTO |

---

## 7. Frontend — `prestamos.jsp`

Página JSP con formulario HTML + JavaScript (fetch API, mismo estilo que `index.jsp`).

### Secciones de la página:
1. **Selector de cliente** — dropdown que carga clientes via GET `/api/cliente`
2. **Info de cuentas** — al seleccionar cliente, muestra sus cuentas via GET `/api/cuenta?idCliente=X`
3. **Formulario de simulación** — campos: moneda (dropdown), monto (input number), cuotas (input number)
4. **Resultado** — tabla/card que muestra: monto, tasa aplicada (%), valor cuota, total, moneda

---

## 8. Orden de Implementación

| Paso | Tarea | Dependencia |
|---|---|---|
| 1 | Script SQL: crear tablas + datos iniciales | — |
| 2 | Entities (domain) | — |
| 3 | DTOs | — |
| 4 | DAOs: interfaces | Entities |
| 5 | DAOs: implementaciones MySQL | Interfaces + DbManager + SQL |
| 6 | `SimuladorPrestamo` | DAOs |
| 7 | Servlets de entidades (Cliente, Cuenta, Moneda, Tasa) | DAOs + DTOs |
| 8 | `SimulacionServlet` | SimuladorPrestamo |
| 9 | `prestamos.jsp` (frontend) | Todos los servlets |
| 10 | Test manual end-to-end | Todo |

---

## 9. Archivos Nuevos (resumen)

- `prestamos-schema.sql` (raíz del proyecto)
- 4 entities en `prestamos/domain/`
- 4 interfaces DAO en `prestamos/domain/`
- 4 implementaciones DAO en `prestamos/infrastructure/`
- 1 servicio en `prestamos/application/`
- 5 DTOs en `prestamos/dto/`
- 5 servlets en `servlet/`
- 1 JSP en `webapp/prestamos.jsp` (reemplaza el spec actual)

**Total: ~20 archivos nuevos**
