public class App {
    public static void main(String[] args) throws Exception {
       ArbolValidacion();
    }

    public static void ArbolValidacion(){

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
        System.out.println("El arbol cumple la propiedad de orden? "+objTree.isBinaryTree(n15));

    }

}
