package Lesson21;

public class MyThread extends Thread{
    private static int count;
    public synchronized static void counter(){
        count++;
    }

    public void run(){
        for (int i=0;i<1000;i++){
            System.out.println(i);
            counter();
        }

    }
}
