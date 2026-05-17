package com.mycompany.arbolbts;

class Nodo {
    
    int valor;
    Nodo izquierdo, derecho;
    
    public Nodo(int valor){
        this.valor = valor;
        izquierdo = derecho = null; 
    }

}

class ArbolBST {
    Nodo raiz;
    
    Nodo insertRec(Nodo root, int valor){
        if (root == null) return new Nodo(valor);
        
        if (valor < root.valor) 
                root.izquierdo=insertRec(root.izquierdo, valor);
        else if (valor > root.valor)
            root.derecho=insertRec(root.derecho, valor);
        
        return root;
    }
    
    void insert(int valor){
        raiz = insertRec(raiz, valor);
    }
    
    boolean searchRec(Nodo root, int valor){
        if (root== null) return false;
        if (root.valor == valor) return true;
        
        if (valor < root.valor)
            return searchRec(root.izquierdo, valor);
        else
            return searchRec(root.derecho, valor);
    }
    
    boolean search(int valor){
        return searchRec(raiz, valor);
    }
    
    Nodo deleteRec(Nodo root, int valor){
        if (root == null) return null;
        
        if (valor < root.valor)
            root.izquierdo = deleteRec(root.izquierdo, valor);
        else if (valor > root.valor)
            root.derecho = deleteRec(root.derecho, valor);
        else{
            if(root.izquierdo == null)
                return root.derecho;
            else if(root.derecho == null)
                return root.izquierdo;
            
            root.valor = minValor(root.derecho);
            root.derecho = deleteRec(root.derecho, root.valor);
        }
        return root;
    }
    
    int minValor(Nodo root){
        while (root.izquierdo != null)
            root = root.izquierdo;
        return root.valor;
    }
    
    void delete(int valor){
        raiz = deleteRec(raiz, valor);
    }
    void inOrder(Nodo root){
        if(root != null){
            inOrder(root.izquierdo);
            System.out.print(root.valor + " ");
            inOrder(root.derecho);
        }
    }
    
    void preOrder(Nodo root){
        if(root != null){
            System.out.print(root.valor + " ");
            preOrder(root.izquierdo);
            preOrder(root.derecho);
        }
    }
    
    void postOrder(Nodo root){
        if (root != null){
            postOrder(root.izquierdo);
            postOrder(root.derecho);
            System.out.print(root.valor + " ");
        }
    }
}

public class ArbolBTS {
    public static void main(String[] args){
        
        ArbolBST arbol = new ArbolBST();
        
        arbol.insert(50);
        arbol.insert(30);
        arbol.insert(70);
        arbol.insert(20);
        arbol.insert(40);
        arbol.insert(60);
        arbol.insert(80);
        
        System.out.println("InOrder: ");
        arbol.inOrder(arbol.raiz);
        
        System.out.println("\nBuscar 40: " + arbol.search(40));
        
        arbol.delete(20);
        
        System.out.println("\nDespues de eliminar 20: ");
        arbol.inOrder(arbol.raiz);
        
    }
}
