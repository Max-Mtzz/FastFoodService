package com.example.fastfoodservice.datastructure;

import com.example.fastfoodservice.dto.Pedido;

public class SinglyLinkedList {

    //Clase interna Node que representa cada nodo de la lista
    private static class Node {
        Pedido pedido; // Objeto Pedido almacenado en el nodo
        Node next;     // Referencia al siguiente nodo en la lista

        //Constructor que inicializa el nodo con un pedido
        Node(Pedido p) { 
            this.pedido = p; 
            this.next = null;//no es necesario pero no esta de mas ya que por defecto es null
        }
    }

    //Referencia al primer nodo de la lista
    private Node head;

    //Contador de elementos de la lista
    private int size;

    //Método para agregar un pedido
    public void add(Pedido pedido){
        //Se crea un nuevo nodo con el pedido recibido
        Node newNode = new Node(pedido);

        //Si la lista está vacía el nuevo nodo se convierte en la cabeza
        if (head == null){
            head = newNode;
        } else {
            //Si no está vacía se recorre hasta el último nodo
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            //El último nodo apunta al nuevo nodo
            current.next = newNode;
        }

        //Se incrementa el tamaño de la lista
        size++;
    }

    //Método para buscar un pedido por su id
    public Pedido findById(int id) {
        //Se comienza desde la cabeza
        Node current = head;

        //Se recorre toda la lista
        while (current != null) {
            //Si el id del pedido coincide se devuelve el pedido
            if (current.pedido.getId() == id) return current.pedido;

            //Se avanza al siguiente nodo
            current = current.next;
        }

        //Si no se encuentra el pedido, se retorna null
        return null;
    }

    //Método para eliminar un pedido por su id
    public boolean remove(int id) {
        //Si la lista está vacía, no hay nada que eliminar
        if (head == null) return false;

        //Si el pedido a eliminar está en la cabeza
        if (head.pedido.getId() == id) {
            head = head.next; //La cabeza pasa a ser el siguiente nodo
            size--;          //Se decrementa el tamaño
            return true;
        }

        //Referencias para recorrer la lista
        Node prev = head;        //Nodo anterior
        Node current = head.next; //Nodo actual

        //Se recorre la lista hasta encontrar el pedido o llegar al final
        while (current != null) {
            if (current.pedido.getId() == id) {
                //Se enlaza el nodo anterior con el siguiente del actual
                prev.next = current.next;
                size--; //Se decrementa el tamaño
                return true;
            }

            //Se avanza en la lista
            prev = current;
            current = current.next;
        }

        //Si no se encontró el pedido se retorna false
        return false;
    }

    //Método para mostrar el tamaño de la lista
    public int size(){
        return size;
    }

    //Convierte la lista enlazada a un arreglo de pedidos
    public Pedido[] toArray() {
        //Si la lista está vacía se retorna un arreglo vacío
        if (size == 0) {
            return new Pedido[0];
        }

        //Se crea un arreglo con el tamaño exacto de la lista
        Pedido[] array = new Pedido[size];

        //Se comienza desde la cabeza
        Node actual = head;
        int i = 0;

        //Se recorren los nodos y se copian los pedidos al arreglo
        while (actual != null) {
            array[i++] = actual.pedido;
            actual = actual.next;
        }

        //Se retorna el arreglo lleno
        return array;
    }

    //Método que inicia el cálculo recursivo del monto total
    public double montoTotal(){
        return total(head);
    }

    //Método privado recursivo para sumar los montos de todos los pedidos
    private double total(Node node){
        //Caso base
        if (node == null) return 0.0;

        // Se suma el monto del pedido actual con el resultado del siguiente nodo
        return node.pedido.getMonto() + total(node.next);
    }
}