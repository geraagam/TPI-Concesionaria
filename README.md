# Concesionaria Multimarcas

Sistema de consola en Java para gestionar el stock de una concesionaria que vende **autos, camionetas y motos**, nuevos (0 km) y usados.
Trabajo Final Integrador — Programación II, Tecnicatura Universitaria en Programación (UTN FRRe) — 2026.

## Qué hace

- Alta de vehículos (auto, camioneta o moto) con validación de todos los datos.
- Listado del stock, búsqueda por marca y baja por patente.
- Valor total del stock.
- Los datos se guardan en `vehiculos.dat` y se recuperan al volver a abrir el programa.

## Requisitos

- Java 8 o superior (JDK, para poder compilar).

## Cómo compilar y ejecutar

Desde la carpeta del proyecto (la que contiene `concesionaria/` y `vehiculos.dat`):

**Linux / macOS**
```
javac -encoding UTF-8 -d out $(find concesionaria -name "*.java")
java -cp out concesionaria.Main
```

**Windows (CMD)**
```
dir /s /b concesionaria\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
java -cp out concesionaria.Main
```

**Desde un IDE (Eclipse, IntelliJ, NetBeans):** importar la carpeta como proyecto Java, marcar la raíz como carpeta de fuentes y ejecutar `concesionaria.Main`.

> El programa busca `vehiculos.dat` en la carpeta **desde la que se ejecuta**. Ejecutalo siempre desde la raíz del proyecto para ver los datos de ejemplo.
> Si aparece "No se pudo cargar el inventario" con un `vehiculos.dat` de una versión anterior, borrá ese archivo y volvé a iniciar.

## Menú

```
1. Agregar vehículo     4. Eliminar vehículo
2. Listar vehículos     5. Valor total stock
3. Buscar por marca     0. Salir
```

Los ingresos inválidos (letras donde va un número, textos vacíos, opciones fuera de rango) se vuelven a pedir sin cortar el programa.
Los datos que violan una regla de negocio (año fuera de rango, precio ≤ 0, patente repetida, etc.) se informan con un mensaje claro.

## Estructura del proyecto

```
concesionaria/
├── Main.java                         Punto de entrada: conecta las capas
├── presentacion/ConsolaConcesionaria Menú y lectura por teclado
├── negocio/ConcesionariaService      Reglas de negocio
├── datos/PersistenciaVehiculos       Lectura y escritura de vehiculos.dat
├── modelo/                           Vehiculo (abstracta), Auto, Camioneta, Moto,
│                                     Mostrable (interfaz), Inventario<T> (genérica),
│                                     enums: Condicion, TipoCarroceria, TipoMoto, TipoVehiculo
└── excepciones/                      AnioInvalido, DatoInvalido, VehiculoDuplicado, VehiculoNoEncontrado
docs/
├── Documentacion_Tecnica.md          Arquitectura, decisiones, reglas y cobertura de la consigna
├── uml/                              Diagramas de clases (PNG y fuente .dot)
└── Java Doc/                              JavaDoc generado (abrir index.html)
vehiculos.dat                         Datos de ejemplo (5 vehículos)
```

## Documentación

- **Código comentado:** todos los archivos `.java` tienen un comentario en cada línea relevante (con `//`) además del JavaDoc, para poder entender qué hace cada instrucción.
- **Documentación técnica:** [`docs/Documentacion_Tecnica.md`](docs/Documentacion_Tecnica.md)
- **Guía para explicar el programa:** [`docs/Guia_Explicacion_Programa.md`](docs/Guia_Explicacion_Programa.md)
- **Diagramas UML:** [`docs/uml/modelo.png`](docs/uml/modelo.png) y [`docs/uml/arquitectura.png`](docs/uml/arquitectura.png)
- **JavaDoc:** abrir `docs/Java Doc/index.html` en el navegador. Para regenerarlo:
  ```
  javadoc -encoding UTF-8 -docencoding UTF-8 -d "docs/Java Doc" -sourcepath . -subpackages concesionaria
  ```
- **Regenerar los diagramas** (requiere [Graphviz](https://graphviz.org)): `dot -Tpng -Gdpi=130 docs/uml/modelo.dot -o docs/uml/modelo.png`
