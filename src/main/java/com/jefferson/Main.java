package com.jefferson;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        BlockingQueue<Integer> queue = new BlockingQueue<>(5);

        Thread producer = new Thread(() -> {
            for(int i = 0; i < 10; i++) {
                try {
                    Thread.sleep(100);
                    queue.enqueue(i);
                    System.out.println("Value sent: " + i);
                } catch (InterruptedException e) {
                    System.out.println("Thread " + Thread.currentThread().getName() + "interrupted");
                }
            }
        });

        Thread consumer = new Thread(() -> {
           for(int i = 0; i < 10; i++) {
               try {
                   Thread.sleep(200);
                   Integer value = queue.dequeue();
                   System.out.println("Value received: " + value);
               } catch (InterruptedException e) {
                   System.out.println("Thread " + Thread.currentThread().getName() + "interrupted");
               }
           }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }
}