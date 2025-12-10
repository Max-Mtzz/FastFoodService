package com.example.fastfoodservice.datastructure;

import com.example.fastfoodservice.dto.Pedido;

public class ArrayQueue {
    private Pedido[] arr;//creamos un arreglo de pedidos
    private int front;
    private int rear;
    private int size;

    //Constructor arreglo de objetos
    public ArrayQueue(int initialCapacity){
        arr = new Pedido[initialCapacity];
        this.front = 0;//Le asignamos el valor 0 al inicio, al fin y al tamaño
        this.rear = 0;
        this.size = 0;
    }

    //expansion simple cuando la cola se llena, duplicamos capacidad
    private void ensureCapacity(){
        if(size < arr.length) return;//si el tamaño es menor a la longitud del arreglo ahi muere
        int newCap = arr.length *2;//aumentamos la capacidad duplicando la longitud del arreglo
        Pedido[] newArr = new Pedido[newCap];//Creamos un nuevo arreglo con la nueva capacidad
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[(front+i) % arr.length];//Pasamos los datos
        }
        arr = newArr; //El arreglo original ahora vale al nuevo
        front = 0;//El frente vale 0
        rear = size;//y el final es igual al tamaño
    }

    public void offer(Pedido pedido){
        ensureCapacity();
        arr[rear] = pedido;//Agregar un nuevo pedido en rear (posición)
        rear = (rear+1)%arr.length;//Calculo del rear, si llega al final se reinicia en 0
        //aumentamos el tamaño
        size++;
    }

    public Pedido poll() {
        if (isEmpty()) return null;
        Pedido p = arr[front];//Ubicamos el elemento a retirar
        arr[front] = null;//Limpiamos elemento en la posición front
        front = (front + 1) % arr.length;//Calculamos el nuevo frente (nueva posición)
        size--;//se reduce el tamaño de la Queue
        return p;//Devolvemos el elemento eliminado
    }

    public boolean isEmpty() { return size == 0; }

    // eliminar por id (se recorre y reconstruye)
    public boolean removeById(int id) {
        if (isEmpty()) return false;
        boolean removed = false;//incializamos bandera
        //creamos un nuevo arreglo del mismo tamaño que el actual, este sera el reconstruido
        Pedido[] newArr = new Pedido[arr.length];
        int idx = 0;//Inicializamos el indice para recorrer la posicion actual en el nuevo arreglo
        for (int i = 0; i < size; i++) {
            //Obtenemos el pedido actual, y lo almacenamos en la variable temporal
            Pedido p = arr[(front + i) % arr.length];
            if (p != null && p.getId() == id) {//si la variable temporal no esta vacia y es igual al id
                removed = true;//cambia la bandera a true
                continue;//salta el resto del codigo dentro del bucle para esta iteracion
            }
            //si no era o estaba vacio se pasa p al nuevo arreglo en la posicion idx
            newArr[idx++] = p;//se incrementa inmediatamente para la proxima copia
        }
        arr = newArr;//reemplazamos el arreglo original por el nuevo reconstruido
        front = 0;//frente vale 0
        rear = idx % arr.length;//el nuevo final se calcula usando el valor final de idx
        size = idx;//el tamaño se actualiza al valor final de idx
        return removed;//regresamos la bandera indicando si se elimino al menos una instancia del id buscado
    }
}
