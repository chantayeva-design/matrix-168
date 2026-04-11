package Mentor.Lesson11;

public class MessagePrinter implements Runnable {
    String message;
    String name;
    int repeatCount;

    MessagePrinter(String message, int repeatCount, String name) {
        this.message = message;
        this.repeatCount = repeatCount;
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 0; i <= repeatCount; i++) {
            System.out.println(message + i + " " + name);

            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
