package com.softserve.academy.module15.homework.task1;

public class Task1 {

    public static void main(String[] args) throws InterruptedException {
        Worker worker1 = new Worker("Thread 1");
        Worker worker2 = new Worker("Thread 2");
        Worker worker3 = new Worker("Thread 3");

        worker1.start();
        worker2.start();

        worker1.join();
        worker2.join();

        worker3.start();
    }

}
