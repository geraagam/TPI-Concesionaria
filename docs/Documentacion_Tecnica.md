# Documentación técnica — Concesionaria Multimarcas

Trabajo Final Integrador de Programación II (UTN FRRe, 2026).

## 1. Objetivo

Aplicación de consola en Java que administra el stock de una concesionaria multimarcas: autos, camionetas y motocicletas, nuevos o usados.
Cada vehículo registra patente, marca, modelo, año, color, kilometraje, **precio (valor comercial)**, condición (nuevo/usado) y su dato propio (carrocería o estilo de moto).

## 2. Arquitectura en capas

![Arquitectura en capas](uml/arquitectura.png)

| Capa | Paquete | Clase | Responsabilidad |
|---|---|---|---|
| Presentación | `presentacion` | `ConsolaConcesionaria` | Menú, lectura con `Scanner`, mensajes. No tiene reglas de negocio ni toca archivos. |
| Negocio | `negocio` | `ConcesionariaService` | Patente única, altas, bajas, búsquedas, valor total del stock. No imprime ni lee teclado. |
| Datos | `datos` | `PersistenciaVehiculos` | Leer y escribir `vehiculos.dat`. |
| Modelo | `modelo` | `Vehiculo`, `Auto`, `Camioneta`, `Moto`, `Inventario<T>`, enums, `Mostrable` | Entidades del dominio y sus reglas de validación. |
| Excepciones | `excepciones` | 4 clases | Errores propios del dominio. |

`Main` solo crea las piezas y las conecta: carga el inventario, se lo entrega al servicio y el servicio a la consola.
Dependencias: `Consola → Servicio → (Inventario, Persistencia)`. La consola nunca accede directamente a la lista ni al archivo.

**Flujo de "Agregar vehículo":**
1. La consola pide y valida el *formato* de cada dato (número, texto no vacío, opción del menú).
2. Llama a `servicio.agregarAuto(...)` (o camioneta/moto).
3. El servicio crea el objeto; el constructor de `Vehiculo` valida las *reglas del dominio* y lanza una excepción propia si algo no se cumple.
4. El servicio verifica que la patente no exista, agrega al `Inventario` y le pide a `PersistenciaVehiculos` que guarde.
5. La consola captura las excepciones y muestra el mensaje.

## 3. Modelo de dominio

![Diagrama de clases del modelo](uml/modelo.png)

- **`Vehiculo`** (abstracta): atributos comunes, validaciones, `toString`, `equals` y `hashCode` por patente. Implementa `Mostrable` y `Serializable`.
- **`Auto`, `Camioneta`, `Moto`**: heredan de `Vehiculo`, agregan su dato propio y sobrescriben `mostrarDetalle()`.
- **`Mostrable`** (interfaz): contrato `String mostrarDetalle()`. Devuelve el texto en lugar de imprimirlo, así el modelo no depende de la consola.
- **Enums:** `Condicion` (NUEVO, USADO), `TipoCarroceria`, `TipoMoto`, `TipoVehiculo` (AUTO, CAMIONETA, MOTO). Reemplazan textos o números sueltos.
- **`Inventario<T>`**: contenedor genérico basado en un `ArrayList<T>`; se usa como `Inventario<Vehiculo>`, así el compilador impide guardar algo que no sea un vehículo.

**Polimorfismo:** la consola recorre `Vehiculo`s y llama a `mostrarDetalle()`; Java ejecuta la versión de `Auto`, `Camioneta` o `Moto` según el objeto real.

**JavaBean / POJO / Wrappers:** atributos privados, constructor vacío, getters y setters. `anio` y `km` son `Integer`, `precio` es `Double`; en la consola se usan `Integer.parseInt` y `Double.parseDouble`. La patente no tiene setter porque es la clave del vehículo.

## 4. Reglas de negocio

| Dato | Regla | Dónde se controla | Excepción |
|---|---|---|---|
| Patente, marca, modelo, color | No vacíos. La patente se guarda sin espacios y en mayúsculas. | `Vehiculo` | `DatoInvalidoException` |
| Año | Entre 1900 y el año próximo (se calcula con la fecha actual). | `Vehiculo` | `AnioInvalidoException` |
| Kilometraje | No negativo. Un vehículo **nuevo** debe tener 0 km. | `Vehiculo` | `DatoInvalidoException` |
| Precio | Mayor a cero. | `Vehiculo` | `DatoInvalidoException` |
| Carrocería / tipo de moto | Obligatorio. | `Auto`, `Camioneta`, `Moto` | `DatoInvalidoException` |
| Patente | No puede repetirse (sin distinguir mayúsculas). | `ConcesionariaService` | `VehiculoDuplicadoException` |
| Baja | La patente debe existir. | `ConcesionariaService` | `VehiculoNoEncontradoException` |

Las reglas están en el modelo y el servicio, no en la consola: si mañana hubiera otra interfaz (gráfica o web), las reglas se conservarían.

## 5. Excepciones propias

Las cuatro extienden `Exception` (verificadas): el compilador obliga a tratarlas.
La consola las captura y muestra `e.getMessage()` al usuario, así que un dato inválido nunca cierra el programa.
También se captura `IOException` (fallos al guardar) y `NumberFormatException` (al leer números).

## 6. Colecciones y genéricos

- **`List`:** `Inventario<T>` guarda los elementos en un `ArrayList<T>`. `buscarPorMarca()` devuelve un `List<Vehiculo>`.
- **Clase genérica:** `Inventario<T>`, reutilizable con cualquier tipo.
- **Métodos genéricos:** `Vehiculo.requerir(T, String)` (rechaza nulos) y `ConsolaConcesionaria.elegir(Scanner, String, E[])` (menú numerado para cualquier enum, `E extends Enum<E>`).
- **`equals` / `hashCode` / `toString`:** en `Vehiculo`; igualdad por patente. `Inventario.contiene()` usa `equals`, y así el servicio detecta patentes repetidas.

## 7. Persistencia

Se usa **serialización de Java** (`ObjectOutputStream` / `ObjectInputStream`) sobre el archivo `vehiculos.dat`, en la carpeta de ejecución.
- Se guarda después de cada alta, cada baja y al salir.
- Al iniciar, `Main` carga el archivo; si no existe, arranca con un inventario vacío.
- `Vehiculo` e `Inventario` implementan `Serializable` con `serialVersionUID = 2L`. Si el archivo viene de una versión anterior (UID 1, sin precio), el programa lo informa y hay que borrarlo.

## 8. Interfaz de consola

Menú con opciones 1–5 y 0. Funciones de lectura reutilizables (`leerTexto`, `leerEntero`, `leerDecimal`, `elegir`) que repiten la pregunta hasta recibir un dato válido: sin excepciones sin tratar, sin cortar el flujo. El precio acepta coma o punto decimal. Si la entrada se cierra (Ctrl+D), el programa guarda y termina sin error.

## 9. Cobertura de la consigna

| N° | Eje | Dónde se cumple |
|---|---|---|
| 1 | Dominio y abstracción | `modelo` (`Vehiculo` y derivadas) |
| 2 | Arquitectura en capas | `presentacion` / `negocio` / `datos` / `modelo` |
| 3 | POJO / JavaBean | `Vehiculo`, `Auto`, `Camioneta`, `Moto` |
| 4 | Herencia y polimorfismo | `Vehiculo` abstracta + `mostrarDetalle()` |
| 5 | Interfaces | `Mostrable` (más `Iterable` y `Serializable`) |
| 6 | Excepciones | 4 propias + captura en la consola |
| 7 | Enums | `Condicion`, `TipoCarroceria`, `TipoMoto`, `TipoVehiculo` |
| 8 | Consola | `ConsolaConcesionaria` |
| 9 | Wrappers | `Integer`, `Double`, `parseInt`, `parseDouble` |
| 10 | Colecciones y sobreescritura | `List`; `equals`, `hashCode`, `toString` |
| 11 | Persistencia | `PersistenciaVehiculos` (`vehiculos.dat`) |
| 12 | Genéricos | `Inventario<T>`, `requerir`, `elegir` |
| 13 | UML | `docs/uml/modelo.png`, `docs/uml/arquitectura.png` |
| 14 | Documentación | JavaDoc en todas las clases y métodos públicos, comentarios `//` en las líneas clave, `docs/Java Doc`, este documento |

## 10. Pruebas manuales realizadas

Se ejecutó el programa con entradas escritas a propósito para romperlo:
- Letras en el menú, opciones fuera de rango y textos vacíos → se vuelve a pedir, sin errores.
- Año 1850 → mensaje de `AnioInvalidoException`.
- Kilometraje negativo y precio 0 → mensaje de `DatoInvalidoException`.
- Misma patente con otras mayúsculas o espacios (` ab123cd `) → `VehiculoDuplicadoException`.
- Baja de patente inexistente → `VehiculoNoEncontradoException`.
- Alta, cierre y nueva ejecución → los datos persisten.
- Archivo `.dat` de versión anterior → mensaje claro en lugar de un error sin tratar.

## 11. Limitaciones y mejoras posibles

- `Auto` y `Camioneta` son casi idénticas (ambas tienen carrocería). Se mantuvieron separadas porque la consigna las nombra como tipos distintos.
- La búsqueda por patente y por marca recorre la lista completa; para el tamaño de stock de una concesionaria alcanza. Con muchos datos convendría un índice por patente.
- Serialización: simple, pero frágil si cambian las clases. Alternativas: CSV o base de datos SQL.
- No hay opción de modificar un vehículo ya cargado (los setters existen y validan, falta el menú).
- No hay pruebas automáticas (JUnit); las pruebas fueron manuales.
- Moneda única (pesos), sin conversión.
