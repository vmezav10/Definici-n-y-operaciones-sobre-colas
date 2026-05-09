/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.colaejemplo;

import java.util.Queue;
import java.util.ArrayDeque;

public class Colaejemplo {

    public static void usarQueue() {
        Queue<Integer> cola = new ArrayDeque<>();

        cola.add(100);//frente
        cola.add(200);
        cola.add(300);// fin

        System.out.println("Cola (Queue): " + cola);

        System.out.println("Elemento eliminado: " + cola.poll());
        System.out.println("Frente actual: " + cola.peek()); 

        System.out.println("Cola final: " + cola);
    }

    static class ColaArray {
        int[] arreglo;
        int frente;
        int fin;
        int tamaño;
        int capacidad;
        
        public ColaArray(int capacidad) {
            this.capacidad = capacidad;
            arreglo = new int[capacidad];
            frente = 0;
            fin = -1;
            tamaño = 0;
        }
    
        public void enqueue(int valor) {
            if (tamaño == capacidad) {
                System.out.println("Cola llena");
                return;
            }
            
            fin = (fin + 1) % capacidad;
            arreglo[fin] = valor;
            tamaño++;
        }

        public int dequeue() {
            if (tamaño == 0) {
                System.out.println("Cola vacía");
                return -1;
            }
            int valor = arreglo[frente];
            frente = (frente + 1) % capacidad;
            tamaño--;
            return valor;
        }

        public int peek() {
            if (tamaño == 0) {
                return -1;
            }
            return arreglo[frente];
        }

        public void mostrar() {
            System.out.print("Cola (Array): ");
            for (int i = 0; i < tamaño; i++) {
                System.out.print(arreglo[(frente + i) % capacidad] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        System.out.println("=== USANDO Queue ===");
        usarQueue();

        System.out.println("\n=== USANDO ARRAY ESTÁTICO ===");
        ColaArray cola = new ColaArray(5);

        cola.enqueue(1);
        cola.enqueue(2);
        cola.enqueue(3);

        cola.mostrar();

        System.out.println("Elemento eliminado: " + cola.dequeue());
        cola.mostrar();

        System.out.println("Frente actual: " + cola.peek());
    }
}
