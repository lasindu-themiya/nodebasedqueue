package com.example;

public class Main {
    public static void main(String[] args) {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();

        queue.dequeue();
        queue.display();  

        queue.enqueue(40);
        queue.display(); 

        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.display();

        queue.dequeue(); 
    }
}