
public class PruebasArbol {

    //Objeto utilizado para llamar al metodo que valida el arbol.
    private static final binaryTree arbol = new binaryTree();

    public static void main(String[] args) {
        
        //Un arbol vacio cumple la propiedad de orden.
        probar("Árbol vacío", null, true);

        //Un arbol con un solo nodo tambien es valido.
        probar("Un solo nodo", nodo(10), true);

        //Construccion de un arbol binario de busqueda valido:
        Nodo valido = nodo(15);
        valido.left = nodo(6);
        valido.right = nodo(18);
        valido.left.left = nodo(3);
        valido.left.right = nodo(7);
        valido.right.left = nodo(17);
        valido.right.right = nodo(20);
        probar("Árbol válido con varios niveles", valido, true);

        //Segundo árbol válido: contiene varios nodos a la izquierda.
        Nodo validoIzquierda = nodo(10);
        validoIzquierda.left = nodo(8);
        validoIzquierda.left.left = nodo(4);
        validoIzquierda.left.right = nodo(9);
        probar("Árbol válido con varios nodos a la izquierda", validoIzquierda, true);

        //Tercer árbol válido: contiene varios nodos a la derecha.
        Nodo validoDerecha = nodo(10);
        validoDerecha.right = nodo(14);
        validoDerecha.right.left = nodo(12);
        validoDerecha.right.right = nodo(18);
        probar("Árbol válido con varios nodos a la derecha", validoDerecha, true);

        //Caso invalido: hay un nodo incorrecto dentro del subarbol izquierdo.
        Nodo izquierdoInvalido = nodo(15);
        izquierdoInvalido.left = nodo(6);
        izquierdoInvalido.right = nodo(25);
        izquierdoInvalido.left.left = nodo(3);
        izquierdoInvalido.left.right = nodo(20);
        probar("Nodo inválido dentro del subárbol izquierdo", izquierdoInvalido, false);

        //Caso invalido: hay un nodo incorrecto dentro del subarbol derecho.
        Nodo derechoInvalido = nodo(15);
        derechoInvalido.left = nodo(6);
        derechoInvalido.right = nodo(18);
        derechoInvalido.right.left = nodo(10);
        derechoInvalido.right.right = nodo(20);
        probar("Nodo inválido dentro del subárbol derecho", derechoInvalido, false);

        //Caso invalido en un nivel mas profundo del subarbol izquierdo.
        //El valor 16 debería estar en el subarbol derecho de 15.
        Nodo errorProfundo = nodo(15);
        errorProfundo.left = nodo(6);
        errorProfundo.left.right = nodo(16);
        probar("Error profundo dentro del subárbol izquierdo", errorProfundo, false);

        System.out.println("Pruebas finalizadas correctamente.");
    }

    //Crea un nodo con la llave recibida.
    private static Nodo nodo(int llave) {
        return new Nodo(llave);
    }

    //Ejecuta una prueba y compara el resultado obtenido con el esperado.
    private static void probar(String nombre, Nodo raiz, boolean esperado) {
        boolean resultado = arbol.isBinaryTree(raiz);

        System.out.printf("%-50s resultado=%-5s esperado=%s%n",
                nombre, resultado, esperado);

        //Si los resultados son diferentes, la prueba falla.
        if (resultado != esperado) {
            throw new AssertionError("Falló la prueba: " + nombre);
        }
    }
}
