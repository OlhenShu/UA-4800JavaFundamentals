package com.softserve.academy.module15.homework.task2;

public class DeadlockDemo {

    public static void main(String[] args) throws InterruptedException {
        Object a = new Object();
        Object b = new Object();
        Thread t1 = new Thread(() -> {
            synchronized (a) {
                System.out.println("Thread 1 Lock 1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (b) {
                    System.out.println("Thread 1 Lock 2");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (b) {
                System.out.println("Thread 2 Lock 2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (a) {
                    System.out.println("Thread 2 Lock 1");
                }
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Main end");
    }

}
