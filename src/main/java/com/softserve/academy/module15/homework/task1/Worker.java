package com.softserve.academy.module15.homework.task1;

public class Worker extends Thread {
    private String msg;

    public Worker(String msg) {
        this.msg = msg;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(msg);
        }
    }
}
