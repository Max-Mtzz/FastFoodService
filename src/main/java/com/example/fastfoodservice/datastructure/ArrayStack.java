package com.example.fastfoodservice.datastructure;

import com.example.fastfoodservice.dto.HistorialOperacion;

public class ArrayStack {
    private HistorialOperacion[] arr;//Representacion del arreglo
    //Indicador de posición
    private int top;

    //Constructor arreglo de objetos
    public ArrayStack(int initiaCapacity){//Inicializa el arreglo con el tamaño que le paso el primero

        arr = new HistorialOperacion[initiaCapacity];
    }

    //Método para añadir capacidad
    private void ensureCapacity(){
        if(top < arr.length) return;//si el tope es menor a la longitud del arreglo ahi muere
        HistorialOperacion[] newArr = new HistorialOperacion[arr.length*2];//aumentamos la capacidad duplicando la longitud del arreglo
        System.arraycopy(arr, 0, newArr, 0, arr.length);//Copia todos los datos anteriores al nuevo arreglo
        arr = newArr;
    }

    //Método para añadir
    public void push(HistorialOperacion operacion){
        ensureCapacity();
        //En la posición 0 le pasamos el valor que recibimos, para que posteriormente lo cambie a 1 y no quede en 0
        arr[top++] = operacion;//Top vale 0, despues top+1
    }

    //Método para eliminar
    public HistorialOperacion pop(){
        //Ver si no esta vacia la pila
        if(isEmpty()) return null;
        HistorialOperacion h = arr[--top];//Obteniendo el ultimo elemento del Stack
        arr[top] = null;
        return h;
    }

    public boolean isEmpty() { return top == 0; }
}
