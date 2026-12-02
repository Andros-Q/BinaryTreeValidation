 class binaryTree {
  Nodo raiz;
  public binaryTree(){

    this.raiz=null;
  }

  //Recorridos Arboles
  //Inorder izq,raiz,der
  public void inorder(Nodo x) {
    if (x != null) {  
        inorder(x.left);//Llamado recursivo
        System.out.print(x.llave + " ");
        inorder(x.right);
    }
  }
    
  //Encuentra el minimo desplazandose bien ala izquerda
  public Nodo treeMinimum(Nodo x){
    while(x.left != null){
        x = x.left;
    }
    return x;//Devuelve el nodo mas pequeño del arbol
  }

  //Encuentra el maximo desplazandome bien ala derecha
  public Nodo treeMax(Nodo x){

    while(x.right != null){
        x = x.right;
    }
    return x;//Devuelve el nodo que vale mas en el arbol
  }
  
  public boolean isBinaryTree(Nodo x){
    
    //Si despues del recorrido x logra llegar a valer null devuelve verdadero
    if(x==null){
        return true;
    }

    //Valido que exista subarbol izquierdo
    if(x.left != null){
        Nodo min= treeMax(x.left);
        //si el nodo mas grande de los de la izquierda es mayor que su padre 
        if(min.llave > x.llave) return false;
        
    }

    //Valido que exista subarbol derecho
    if(x.right != null){
        Nodo max = treeMinimum(x.right);
        if(max.llave < x.llave) return false;
    }

    //Se realizan las llamadas recursivas y ambas deben ser verdaderas para poder validar que cumplen la propiedad de orden
    return isBinaryTree(x.left) && isBinaryTree(x.right);
  }

}
