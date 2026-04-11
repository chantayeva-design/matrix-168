package Mentor.Lesson11;

import java.util.Random;

public class RunnerA implements Runnable {
    private static volatile boolean winnerDeclared = false;
    private String name;
    Random random = new Random();
    int min = 100;
    int max = 400;

    public RunnerA(String name) {
        this.name = name;
    }


    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            if(winnerDeclared) return;
            int randomTime = random.nextInt((max - min) + 1) + min;
            try {
                Thread.sleep(randomTime);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(name + " " + "addim " + i);
        }
        declareWiner();
    }

    public void declareWiner() {
        if (!winnerDeclared) {
            winnerDeclared = true;
            System.out.println("WINNER: " + name);
        }
    }

}
