package com.education.ztu;

public class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(this.getName() + ": Я люблю програмувати!!! (" + (i + 1) + ")");
        }
    }
}