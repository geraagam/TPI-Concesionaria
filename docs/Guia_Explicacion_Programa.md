# Guía para explicar el programa

Esta guía resume qué hace la concesionaria, qué responsabilidad tiene cada clase y cómo se conectan. Los enlaces llevan a las líneas relevantes del código. Si el código cambia, los números de línea podrían moverse.

## Explicación breve

Es un programa de consola para administrar autos, camionetas y motos. Al iniciar, carga el inventario desde un archivo. La consola recibe las opciones y los datos; `ConcesionariaService` aplica las reglas del negocio; las clases del modelo representan y validan los vehículos; y `PersistenciaVehiculos` guarda o recupera el inventario.

## Recorrido general

1. **Inicio:** [`Main.main`](../concesionaria/Main.java#L22) pide cargar los vehículos en la línea 24, crea el servicio en la 25 y conecta la consola en la 26.
2. **Menú:** [`ConsolaConcesionaria.iniciar`](../concesionaria/presentacion/ConsolaConcesionaria.java#L38) muestra las opciones y dirige cada una a su método.
3. **Alta:** la consola recopila los datos y llama al servicio. El servicio crea el tipo de vehículo, verifica la patente, agrega el objeto al inventario y guarda los cambios.
4. **Consulta y baja:** la consola solicita listar, buscar o eliminar; el servicio trabaja con el inventario y devuelve resultados o errores.
5. **Salida:** la consola llama al servicio para guardar el inventario antes de terminar.

## Cómo se conectan las clases

### Inicio y presentación

- **`Main`** es el punto de entrada. Carga el inventario y construye las otras capas: [`Main.java`](../concesionaria/Main.java#L22).
- **`ConsolaConcesionaria`** muestra el menú, lee el teclado y presenta resultados. Recibe un `ConcesionariaService` en su constructor: [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L33). No administra directamente la lista ni escribe archivos.
- **Lectura de datos:** `leerTexto`, `leerEntero` y `leerDecimal` repiten la pregunta si el formato no sirve. El método genérico `elegir` presenta opciones para cualquier `enum`: [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L96), [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L108), [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L120), [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L135).

### Reglas del negocio

- **`ConcesionariaService`** recibe y conserva el inventario: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L36). La consola lo llama para altas, bajas, búsquedas, listados y cálculos.
- Para un alta, los métodos `agregarAuto`, `agregarCamioneta` y `agregarMoto` crean el objeto del tipo elegido: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L57).
- Los tres métodos delegan en `agregarYGuardar`: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L78). Allí se comprueba si el vehículo ya está (`contiene`), se agrega (`agregar`) y se persiste.
- Para eliminar, `eliminarPorPatente` busca el vehículo, lo saca del inventario y guarda el resultado: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L93).
- `buscarPorMarca`, `listar` y `valorTotalStock` contienen otras operaciones de consulta: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L134), [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L144), [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L159).

### Modelo e inventario

- **`Vehiculo`** es abstracta: concentra los datos comunes y sus validaciones. No se crea un `Vehiculo` directamente; se crean sus subclases: [`Vehiculo.java`](../concesionaria/modelo/Vehiculo.java#L19).
- Sus métodos de validación controlan textos, año, kilometraje, precio y coherencia entre condición y kilometraje: [`Vehiculo.java`](../concesionaria/modelo/Vehiculo.java#L68).
- **`Auto`, `Camioneta` y `Moto`** heredan de `Vehiculo`. Cada constructor llama a `super(...)` para validar los datos comunes y luego valida su dato particular: [`Auto.java`](../concesionaria/modelo/Auto.java#L37), [`Camioneta.java`](../concesionaria/modelo/Camioneta.java#L37), [`Moto.java`](../concesionaria/modelo/Moto.java#L37).
- **`Mostrable`** define el contrato `mostrarDetalle()`. Las tres subclases lo implementan para mostrar su información específica: [`Mostrable.java`](../concesionaria/modelo/Mostrable.java#L8), [`Auto.java`](../concesionaria/modelo/Auto.java#L70), [`Camioneta.java`](../concesionaria/modelo/Camioneta.java#L70), [`Moto.java`](../concesionaria/modelo/Moto.java#L70).
- **`Inventario<T>`** es un contenedor genérico basado en `ArrayList<T>`. En el programa se usa como `Inventario<Vehiculo>`: [`Inventario.java`](../concesionaria/modelo/Inventario.java#L16). `agregar`, `contiene` y `eliminar` trabajan con la lista; `iterator()` permite recorrerla con `for-each`: [`Inventario.java`](../concesionaria/modelo/Inventario.java#L27), [`Inventario.java`](../concesionaria/modelo/Inventario.java#L37), [`Inventario.java`](../concesionaria/modelo/Inventario.java#L47), [`Inventario.java`](../concesionaria/modelo/Inventario.java#L75).
- **Enums:** `TipoVehiculo` sirve para elegir qué crear; `Condicion`, `TipoCarroceria` y `TipoMoto` limitan los valores posibles del dominio.

### Guardado y errores

- **`PersistenciaVehiculos`** carga `vehiculos.dat` con `cargar()` y guarda el inventario con `guardar()`: [`PersistenciaVehiculos.java`](../concesionaria/datos/PersistenciaVehiculos.java#L28), [`PersistenciaVehiculos.java`](../concesionaria/datos/PersistenciaVehiculos.java#L51).
- `Main` carga al iniciar; el servicio pide guardar después de un alta o una baja y también ofrece `guardar()` para la salida: [`Main.java`](../concesionaria/Main.java#L24), [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L83), [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L172).
- **Excepciones propias:** `AnioInvalidoException` y `DatoInvalidoException` informan datos inválidos; `VehiculoDuplicadoException` evita patentes repetidas; `VehiculoNoEncontradoException` informa una patente inexistente. La consola las captura y muestra mensajes: [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L185), [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L223).

## Ejemplo para explicar un alta

Podés contar el alta de un auto en este orden:

1. La opción del menú llega a `agregarVehiculo`: [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L54).
2. La consola pregunta el tipo y los datos, y llama al método de alta correspondiente: [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L152).
3. `ConcesionariaService.agregarAuto` construye un `Auto`: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L57).
4. El constructor de `Auto` llama al constructor de `Vehiculo`; allí se validan los datos comunes. `Auto` valida además la carrocería: [`Auto.java`](../concesionaria/modelo/Auto.java#L40), [`Vehiculo.java`](../concesionaria/modelo/Vehiculo.java#L52).
5. `agregarYGuardar` consulta el inventario. Si ya hay un vehículo igual, lanza la excepción de duplicado; si no, agrega y guarda: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L78).
6. La consola captura errores y muestra el resultado: [`ConsolaConcesionaria.java`](../concesionaria/presentacion/ConsolaConcesionaria.java#L185).

## Cómo explicar `equals` y `contains`

`Vehiculo.equals()` considera iguales dos vehículos que tienen la misma patente: [`Vehiculo.java`](../concesionaria/modelo/Vehiculo.java#L299). `Inventario.contiene()` llama a `ArrayList.contains()`, que usa esa comparación: [`Inventario.java`](../concesionaria/modelo/Inventario.java#L37). El servicio usa `contiene()` antes de agregar un vehículo y rechaza el duplicado: [`ConcesionariaService.java`](../concesionaria/negocio/ConcesionariaService.java#L79).

Por eso, `equals` no busca por sí solo: define cómo comparar dos vehículos. `contains` recorre la lista y utiliza esa definición.

## Ejercicio sugerido para agregar vos

Agregá una búsqueda por patente que muestre el vehículo encontrado, sin eliminarlo.

1. En `ConcesionariaService`, agregá un método público `buscarPorPatente(String patente)` que recorra el inventario y devuelva el vehículo correspondiente.
2. Si no encuentra la patente, puede lanzar la excepción ya existente `VehiculoNoEncontradoException`.
3. En `ConsolaConcesionaria`, agregá una opción de menú que pida la patente, llame al servicio y muestre `mostrarDetalle()`.
4. Probalo con una patente existente, una inexistente y una escrita en minúsculas.

Como pista, la baja ya recorre el inventario y compara patentes en [`ConcesionariaService.eliminarPorPatente`](../concesionaria/negocio/ConcesionariaService.java#L93). Usá ese recorrido como referencia, pero asegurate de que la nueva búsqueda solo consulte: **no debe borrar ni guardar cambios**.
