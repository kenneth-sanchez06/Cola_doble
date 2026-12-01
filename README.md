# Estructura de Datos Cola Doble en Java

Implementación genérica de una cola doble en Java respaldada por una lista doblemente enlazada (`Nodo` con referencias `anterior` y `siguiente`) e iterable (`Iterable<Item>`) del frente al final.

## Tecnologías
- Java (`java.util.Iterator`, `java.util.NoSuchElementException`)

## Estructura del proyecto
```text
├── ColaDoble.java
└── README.md
```

## Funcionamiento
- Estructura interna: Utiliza nodos privados (Nodo) con apuntadores anterior y siguiente, manteniendo referencias a inicio, fin y el contador tamanio en tiempo $O(1)$ para inserciones y eliminaciones en ambos extremos.
- Operaciones principales
      - estaVacia() y tamanyo(): Consultan si la estructura está vacía o cuántos elementos contiene.
      - insertaInicio(Item) e insertaFinal(Item): Agregan un elemento no nulo al frente o al final, lanzando NullPointerException si se recibe null.
      - suprimeInicio() y suprimeFinal(): Eliminan y retornan el elemento del inicio o del final, lanzando NoSuchElementException si la cola está vacía.
- Iteración: Provee un iterador que recorre los elementos desde inicio hasta fin.

## Ejecución
- Clona o descarga el repositorio.
- ColocaColoca EjecutaWAV.java y GeneraWAV.java dentro de una carpeta llamada generaWav.

## Autor
Angel Kenneth Sánchez Sandoval
