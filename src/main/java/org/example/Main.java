package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NumberGenerator numberGenerator = new NumberGenerator(3, 100);
        SequenceGenerator s1 = new SequenceGenerator(0, numberGenerator);
        SequenceGenerator s2 = new SequenceGenerator(1, numberGenerator);
        SequenceGenerator s3 = new SequenceGenerator(2, numberGenerator);


        Thread t1 = new Thread(s1, "t1");
        Thread t2 = new Thread(s2, "t2");
        Thread t3 = new Thread(s3, "t3");
        t1.start();
        t2.start();
        t3.start();
    }
}