package com.learning.day10;

public class Day10Test {
    public static void main(String[] args) {
        PrintQueue queue1 = new PrintQueue(3);
        System.out.println(queue1.add("Gear", 120));
        System.out.println(queue1.add("Case", 45));
        System.out.println(queue1.add("Holder", 90));
        System.out.println(queue1.size());
        System.out.println(queue1.totalMinutes());
        System.out.println(queue1.isFull());
        System.out.println(queue1.peek().name());
        System.out.println(queue1.add("Motor", 30));
        System.out.println(queue1.takeNext().name());
        System.out.println(queue1.totalMinutes());
        System.out.println(queue1.add("Motor", 30));
        System.out.println(queue1.snapshot());

        PrintQueue queue2 = new PrintQueue(5);
        System.out.println(queue2.add("Gear", 30));
        System.out.println(queue2.add(new String ("Gear"), 50));
        System.out.println(queue2.add("gear", 60));


        PrintQueue queue3 = new PrintQueue(10);
        System.out.println(queue3.add(new PrintJob("firstTask", 30)));
        System.out.println(queue3.add(new PrintJob("secondTask", 40)));
        String snap1 = queue3.snapshot();
        System.out.println(queue3.takeNext().name());
        System.out.println(queue3.add(new PrintJob("thirdTask", 50)));
        String snap2 = queue3.snapshot();
        System.out.println(snap1 + "\n" + snap2);


        PrintQueue queue4 = new PrintQueue(2);
        PrintJob job = new PrintJob("Gear", 120);
        queue4.add(job);
        System.out.println(queue4.peek() == job);
        System.out.println(queue4.takeNext() == job);
        System.out.println(job.name());
        System.out.println(queue4.isEmpty());


        PrintQueue queue5 = new PrintQueue(1);
        System.out.println(queue5.isEmpty());
        PrintJob job1 = new PrintJob("firstTask", 30);
        System.out.println(queue5.add(job1));
        System.out.println(queue5.add(new PrintJob("secondTask", 200)));
        System.out.println(queue5.isFull());
        System.out.println(queue5.isEmpty());
        System.out.println(queue5.takeNext());
        System.out.println(queue5.takeNext());
        System.out.println(queue5.takeNext());
        System.out.println(queue5.add(new PrintJob("thirdTask", 50)));
        System.out.println(queue5.snapshot());
        System.out.println(queue5.takeNext());
        System.out.println(queue5.add(job1));
        try {
            PrintJob job2 = new PrintJob("first_Task", 30);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        try {
            queue5.add(null);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(queue5.snapshot());
        try {
            System.out.println(queue5.add("1", -1));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(queue5.snapshot());
    }
}
