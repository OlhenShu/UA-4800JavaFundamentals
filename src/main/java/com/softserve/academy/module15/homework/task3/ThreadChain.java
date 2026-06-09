package com.softserve.academy.module15.homework.task3;

public class ThreadChain {

    public static void main(String[] args) {
        new ThreadOne().start();
    }
}

class ThreadOne extends Thread {
    @Override
    public void run() {
        new ThreadTwo().start();
    }
}

class ThreadTwo extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Thread number two");
        }
        new ThreadThree().start();
    }
}

class ThreadThree extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread number three");
        }
    }
}

