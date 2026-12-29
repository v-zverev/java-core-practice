package com.learning.day10;

public class PrintQueue {
    private int size;
    private final PrintJob[] jobsArray;
    public PrintQueue(int capacity) {
        if (capacity < 1 || capacity > 100) {
            throw new IllegalArgumentException("Capacity must be in range 1 - 100!");
        }
        jobsArray = new PrintJob[capacity];
        size = 0;
    }

    public boolean add(PrintJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job can't be NULL!");
        }
        if (isFull()) {
            return false;
        }
        for (int i = 0; i < size(); i++) {
            PrintJob currentPrintJob = jobsArray[i];
            if (currentPrintJob.name().equals(job.name())) {
                return false;
            }
        }
        jobsArray[size] = job;
        size++;
        return true;
    }

    public boolean add(String name, int minutes) {
        return add(new PrintJob(name, minutes));
    }

    public PrintJob peek() {
        return jobsArray[0];
    }

    public PrintJob takeNext() {
        if (size == 0) {
            return null;
        }
        PrintJob nextJob = jobsArray[0];
        for (int i = 0; i < size - 1; i++) {
            jobsArray[i] = jobsArray[i + 1];
        }
        jobsArray[size - 1] = null;
        size--;
        return nextJob;
    }

    public int size() {
        return size;
    }

    public int totalMinutes() {
        int totalMinutes = 0;
        for (int i = 0; i < size(); i++) {
            totalMinutes += jobsArray[i].minutes();
        }
        return totalMinutes;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == jobsArray.length;
    }

    public String snapshot() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            PrintJob currentJob = jobsArray[i];
            sb.append(currentJob.name()).append(":").append(currentJob.minutes());
            if (i != size - 1) {
                sb.append("|");
            }
        }
        return sb.toString();
    }
}
