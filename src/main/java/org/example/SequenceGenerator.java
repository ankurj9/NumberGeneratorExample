package org.example;

public class SequenceGenerator implements Runnable{

    private final int threadId;
    private final NumberGenerator numberGenerator;

    public SequenceGenerator(int threadId, NumberGenerator numberGenerator) {
        this.threadId = threadId;
        this.numberGenerator = numberGenerator;
    }

    @Override
    public void run() {
        numberGenerator.printNumbers(threadId);
    }


}
