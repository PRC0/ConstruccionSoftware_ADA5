# GestorInventario

Módulo de inventario en Java (Maven, JUnit 5) para la asignatura Construcción de Software, UADY.

## Versión 1.1

### Defectos corregidos
| Método | Defecto | Corrección |
|---|---|---|
| `calcularPrecioFinal` | No validaba el porcentaje de descuento. | Lanza `IllegalArgumentException` si el descuento es menor que 0 o mayor que 100. |
| `hayStockSuficiente` | Usaba `>`, por lo que un stock igual a la cantidad solicitada se rechazaba. | Ahora usa `>=`. |
| `generarCodigoLote` | Aceptaba números de lote cero o negativos. | Lanza `IllegalArgumentException` si el número es menor o igual a 0. |

### Pruebas agregadas
`GestorInventarioTest` (JUnit 5, estructura AAA) con 3 pruebas, una por método:
- `calcularPrecioFinal`: descuento 0 % y 100 %, cliente frecuente, descuento negativo o mayor a 100, precio negativo.
- `hayStockSuficiente`: stock exacto, mayor y menor, cantidad cero y stock negativo.
- `generarCodigoLote`: código normalizado, categoría nula o en blanco, número cero o negativo.

### Documentación
- Javadoc en la clase y en todos sus métodos públicos, con `@author`, `@version`, `@param`, `@return` y `@throws`.
- HTML generado en la carpeta `docs/` (abrir `docs/index.html`).
