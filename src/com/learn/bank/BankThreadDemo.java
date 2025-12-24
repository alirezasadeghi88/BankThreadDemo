package com.learn.bank;




public class BankThreadDemo {
    public static void main(String[] args) {


        Runnable printReceipt = new PrintTask("رسید مشتری", 50);

        Runnable sendSMS = new PrintTask("ارسال پیامک", 50);

        Runnable logTransactions = new LogTask(100);

        Thread thread1 = new Thread(printReceipt);
        Thread thread2 = new Thread(sendSMS);
        Thread thread3 = new Thread(logTransactions);



        thread1.start();
        thread2.start();
        thread3.start();
    }
}


class PrintTask implements Runnable {
    private String message;
    private int times;


    public PrintTask(String msg, int t) {
        message = msg;
        times = t;
    }

    @Override
    public void run() {

        for (int i = 0; i < times; i++) {
            System.out.println(message);
        }
    }
}


class LogTask implements Runnable {
    private int lastNum;


    public LogTask(int n) {
        lastNum = n;
    }

    @Override
    public void run() {
        for (int i = 1; i <= lastNum; i++) {
            System.out.println("ثبت تراکنش شماره " + i);
        }
    }
}