package Mentor.Lesson11;

public class MyThread extends Thread {
    String name;

    public MyThread(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println(name + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }


        }
    }
}
