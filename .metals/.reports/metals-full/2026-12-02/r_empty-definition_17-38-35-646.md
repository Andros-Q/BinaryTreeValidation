error id: file:///C:/Users/pipec/Desktop/Java/BinaryTreeValidation/src/App.java:_empty_/binaryTree#raiz#right#right#
file:///C:/Users/pipec/Desktop/Java/BinaryTreeValidation/src/App.java
empty definition using pc, found symbol in pc: _empty_/binaryTree#raiz#right#right#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 384
uri: file:///C:/Users/pipec/Desktop/Java/BinaryTreeValidation/src/App.java
text:
```scala
public class App {
    public static void main(String[] args) throws Exception {
        
        binaryTree objTree= new binaryTree();
        Nodo n15=new Nodo(15);
        Nodo n15 = new Nodo(6);//
        Nodo n15 = new Nodo(18);
        
        Nodo n15 = new Nodo(3);
        Nodo n15 = new Nodo(7);

        Nodo n15 = new Nodo(17);
        objTree.raiz.right.righ@@t = new Nodo(20);

        // Padres de los hijos de 15
    objTree.raiz.left.father = objTree.raiz;
    objTree.raiz.right.father = objTree.raiz;

    // Padres de los hijos de 6
    objTree.raiz.left.left.father = objTree.raiz.left;
    objTree.raiz.left.right.father = objTree.raiz.left;

    // Padres de los hijos de 18
    objTree.raiz.right.left.father = objTree.raiz.right;
    objTree.raiz.right.right.father = objTree.raiz.right;

        System.out.println("");
        System.out.println("Inorder");
        objTree.inorder(objTree.raiz);

        System.out.println("");
        System.out.println("Preorder");
        objTree.preorder(objTree.raiz);

        System.out.println("");
        System.out.println("Postorder");
        objTree.postorder(objTree.raiz);

        System.out.println(objTree.isBinaryTree(objTree.raiz));

    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/binaryTree#raiz#right#right#