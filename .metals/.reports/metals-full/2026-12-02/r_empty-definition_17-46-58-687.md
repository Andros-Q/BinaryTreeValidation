error id: file:///C:/Users/pipec/Desktop/Java/BinaryTreeValidation/src/App.java:java/io/PrintStream#println(+8).
file:///C:/Users/pipec/Desktop/Java/BinaryTreeValidation/src/App.java
empty definition using pc, found symbol in pc: java/io/PrintStream#println(+8).
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1126
uri: file:///C:/Users/pipec/Desktop/Java/BinaryTreeValidation/src/App.java
text:
```scala
public class App {
    public static void main(String[] args) throws Exception {
        
        binaryTree objTree= new binaryTree();
        Nodo n15=new Nodo(15);
        Nodo n6 = new Nodo(6);//
        Nodo n18 = new Nodo(18);
        
        Nodo n3 = new Nodo(3);
        Nodo n7 = new Nodo(7);

        Nodo n17 = new Nodo(17);
        Nodo n20 = new Nodo(20);
        //Definiendo donde van los nodos hijos
        n15.left = n6;
        n15.right = n18;

        n6.left = n3;
        n6.right = n7;

        n18.left = n17;
        n18.right = n20;

        // Padres de los hijos de 15
        n15.left = n6;
        n15.right = n18;

        // Padres de los hijos de 6
        n6.left = n3;
        n6.right = n7;

        // Padres de los hijos de 18
        n18.left = n17;
        n18.right = n20;

        System.out.println("");
        System.out.println("Inorder");
        objTree.inorder(n15);

        System.out.println("");
        System.out.println("Preorder");
        objTree.preorder(n15);

        System.out.println("");
        System.out.println@@("Postorder");
        objTree.postorder(n15);

        System.out.println(objTree.isBinaryTree(objTree.raiz));

    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/io/PrintStream#println(+8).