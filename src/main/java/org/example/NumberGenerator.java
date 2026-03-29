package org.example;

public class NumberGenerator {
    int n;
    int numOfThreads;
    int currentNumber = 1;

    public NumberGenerator( int numOfThreads, int n) {
        this.numOfThreads = numOfThreads;
        this.n = n;
    }

    public void printNumbers(int index) {
        synchronized (this) {
            while(currentNumber< n) {
                while(index !=  currentNumber % numOfThreads) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(Thread.currentThread().getName() + " : " +currentNumber);
                currentNumber++;
                notifyAll();
            }
        }
    }

}