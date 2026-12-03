# Validación de un árbol binario de búsqueda

Implementación en Java de una función booleana que determina si un árbol binario cumple la propiedad de orden a partir de su nodo raíz.

## Problema

Dado el nodo raíz, se verifica que todos los nodos del subárbol izquierdo tengan una llave menor, que todos los del subárbol derecho tengan una llave mayor y que la condición se cumpla recursivamente.

El ejemplo incluido en `App.java` contiene varios nodos a ambos lados:

```text
          15
        /    \\
       6      18
      / \\    /  \\
     3   7  17  20
```

Este árbol cumple la propiedad de orden y el programa imprime el resultado junto con su recorrido inorden.

## Estructura

```text
.
├── src/
│   ├── App.java          # Construcción del ejemplo y ejecución
│   ├── Nodo.java         # Estructura de cada nodo
│   └── binaryTree.java   # Recorridos y validación
├── pruebas/
│   └── PruebasArbol.java # Casos de prueba manuales
└── README.md
```

## Lógica de la solución

`isBinaryTree(Nodo x)` usa recursión: un nodo `null` es válido; luego compara el máximo del subárbol izquierdo y el mínimo del derecho con el nodo actual, y repite el proceso en ambos subárboles. El recorrido inorden visita los nodos como `izquierda → raíz → derecha`.

## Compilar y ejecutar

Requiere Java instalado:

```bash
javac -d bin src/*.java
java -cp bin App
```

Los archivos `.class`, `bin/`, `.vscode/` y `.metals/` están excluidos mediante `.gitignore`.

## Casos de prueba

El archivo `pruebas/PruebasArbol.java` comprueba las siguientes situaciones:

- árbol vacío;
- árbol con un solo nodo;
- árbol válido con varios niveles;
- árbol válido con varios nodos a la izquierda;
- árbol válido con varios nodos a la derecha;
- nodo inválido dentro del subárbol izquierdo;
- nodo inválido dentro del subárbol derecho;
- error profundo dentro de un subárbol.

Cada prueba compara el resultado de `isBinaryTree` con el resultado esperado. Si alguna comparación falla, el programa lanza un error; si todas pasan, muestra `Pruebas finalizadas correctamente.`

Para compilar y ejecutar las pruebas:

```bash
rm -rf /tmp/btv-classes
mkdir -p /tmp/btv-classes
javac -d /tmp/btv-classes src/*.java pruebas/PruebasArbol.java
java -cp /tmp/btv-classes PruebasArbol
```

## Informe

El informe en PDF solicitado se entrega por separado y no forma parte de este repositorio.
